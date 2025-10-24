

import java.util.HashMap;
import java.util.Map;

class HashTableADT<K, V> {
    private Map<K, V> tabla;

    public HashTableADT(int table_size) {
        tabla = new HashMap<>(table_size);
    }

    public void Add(K key, V value) {
        tabla.put(key, value);
    }

    public V valueOf(K key) {
        return tabla.get(key);
    }

    public void Remove(K key) {
        tabla.remove(key);
    }

    public void mostrarContenido() {
        System.out.println("Contenido del HashMap:");
        for (Map.Entry<K, V> entry : tabla.entrySet()) {
            System.out.println("Llave: " + entry.getKey() + " → Valor: " + entry.getValue());
        }
    }
}
