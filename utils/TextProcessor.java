import java.util.Set;
import java.util.List;
import java.util.HashSet;
import java.util.ArrayList;
import java.io.InputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class TextProcessor {

  private Set<String> stopWords = new HashSet<>();

  // initiate constructor 
  public TextProcessor() {
    loadStopWords();
  }

  // Load stopwords from file
  private void loadStopWords() {
    InputStream inputStream = TextProcessor.class
      .getClassLoader()
      .getResourceAsStream("stopwords.txt");

    // check is null
    if (inputStream == null) {
      throw new IllegalArgumentException("stopwords.txt not found in classpath resources");
    }

    try (BufferedReader reader = new BufferedReader(
          new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {

      String line;

      while ((line = reader.readLine()) != null) {
        String cleanedWord = line.trim().toLowerCase();

        // System.out.println(cleanedWord);

        if (!cleanedWord.isEmpty()) {
          stopWords.add(cleanedWord);
        }
      }

      System.out.println("Loaded " + stopWords.size() + " stop words.");

    } catch (Exception e) {
      throw new RuntimeException("Failed to load stopwords.txt", e);
    }
  }

  public List<String> tokenize(String text){

    // check is null
    if (text == null) {
      throw new IllegalArgumentException("stopwords.txt not found in classpath resources");
    }

    // Normalize input
    String normalizedText = text.toLowerCase();
    String[] rawTokens = normalizedText.split("[^a-zA-Z0-9]+");
    List<String> tokens = new ArrayList<>();

    // loop through normalized words and add to list
    for (String token: rawTokens){
      if (token.isEmpty()) continue;
      if (stopWords.contains(token)) continue;
      tokens.add(token);
    }
    return tokens;
  }

}
