/*     TODO
Name: Randy Duong, Peter Wang
Design Recipe and Data Definition of Class:

*/
public class HashTable<K, V> implements MyMap<K, V> {
  
  private HashNode<K, V>[] table;
  private int size;

  public HashTable(HashNode<K, V>[] table, int size) {
    this.table = table;
    this.size = size;
  }

  public static <K, V> HashTable<K, V> emptyTable() {
    HashNode<K, V>[] table = new HashNode[10];

    return new HashTable(table, 10);


  }

  public V getItem(K key) {
    return
  }

  public void setItem(K key, V value) {

  }

  public void removeItem(K key) {

  }

  public boolean contains(K key) {

  }


  public int size() {
    return size;
  }

  public HashNode<K, V> entries() {

  }
}
