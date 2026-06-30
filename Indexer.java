import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;


public class Indexer {

  // create class variables
  private TextProcessor tp;
  private Map<String, Set<String>> invertedIndex = new HashMap<>();

  // initiate constructor
  public Indexer(TextProcessor tp){
    this.tp = tp;
  }

  public void addDocument(Document doc){

    // check if null
    if (doc == null) {
      throw new IllegalArgumentException("Document object is null");
    }

    var tokens = tp.tokenize(doc.getContent());

    // loop through docs and add to inverted index
    for (String tk : tokens) {
      Set<String> docs = invertedIndex.computeIfAbsent(tk, k -> new HashSet<>());
      docs.add(doc.getId());
    }

  }
}
