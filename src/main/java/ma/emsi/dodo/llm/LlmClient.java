package ma.emsi.dodo.llm;

import dev.langchain4j.data.document.parser.apache.tika.ApacheTikaDocumentParser;
import dev.langchain4j.data.document.splitter.DocumentSplitters;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.embedding.onnx.bgesmallenv15.BgeSmallEnV15EmbeddingModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.rag.DefaultRetrievalAugmentor;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.rag.query.router.LanguageModelQueryRouter;
import dev.langchain4j.rag.query.router.QueryRouter;
import dev.langchain4j.rag.query.transformer.CompressingQueryTransformer;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import jakarta.enterprise.context.Dependent;

import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.io.UncheckedIOException;
import java.time.Duration;
import java.util.Map;

@Dependent
public class LlmClient implements Serializable {

    // Partage par toutes les pages : les PDF ne sont lus qu'une fois
    private static QueryRouter router;

    private String systemRole;
    private Assistant assistant;
    private ChatMemory chatMemory;

    public LlmClient() {
        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(System.getenv("GEMINI_KEY"))
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .timeout(Duration.ofSeconds(60))
                .build();

        this.chatMemory = MessageWindowChatMemory.withMaxMessages(20);
        this.assistant = AiServices.builder(Assistant.class)
                .chatModel(model)
                .chatMemory(chatMemory)
                .retrievalAugmentor(DefaultRetrievalAugmentor.builder()
                        .queryTransformer(new CompressingQueryTransformer(model))
                        .queryRouter(router(model))
                        .build())
                .build();
    }

    private static synchronized QueryRouter router(ChatModel model) {
        if (router == null) {
            EmbeddingModel em = new BgeSmallEnV15EmbeddingModel();
            router = new LanguageModelQueryRouter(model, Map.of(
                    retriever("/rag.pdf", em), "Cours sur le RAG et le fine-tuning",
                    retriever("/doc2.pdf", em), "CV de Dodo Tahirou Abdoulsalam"));
        }
        return router;
    }

    private static ContentRetriever retriever(String file, EmbeddingModel em) {
        try (InputStream in = LlmClient.class.getResourceAsStream(file)) {
            var document = new ApacheTikaDocumentParser().parse(in);
            var segments = DocumentSplitters.recursive(300, 30).split(document);
            var store = new InMemoryEmbeddingStore<TextSegment>();
            store.addAll(em.embedAll(segments).content(), segments);
            return EmbeddingStoreContentRetriever.builder()
                    .embeddingStore(store).embeddingModel(em)
                    .maxResults(2).minScore(0.5).build();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public void setSystemRole(String systemRole) {
        this.systemRole = systemRole;
        chatMemory.clear();
        chatMemory.add(SystemMessage.from(systemRole));
    }

    public String envoyerQuestion(String question) {
        return assistant.chat(question);
    }
}
