public class Main {
    public static void main(String[] args) {
        HashTableADT<Integer, Libro> hashLibros = new HashTableADT<>(10);
        hashLibros.Add(1, new Libro("Cien años de soledad", "Gabriel García Márquez", 1967));
        hashLibros.Add(2, new Libro("El principito", "Antoine de Saint-Exupéry", 1943));
        hashLibros.Add(3, new Libro("1984", "George Orwell", 1949));
        hashLibros.Add(4, new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 1605));
        hashLibros.Add(5, new Libro("Fahrenheit 451", "Ray Bradbury", 1953));
        hashLibros.Add(6, new Libro("Crimen y castigo", "Fiódor Dostoyevski", 1866));
        hashLibros.Add(7, new Libro("La Odisea", "Homero", -800));
        hashLibros.Add(8, new Libro("Orgullo y prejuicio", "Jane Austen", 1813));
        hashLibros.Add(9, new Libro("El Hobbit", "J.R.R. Tolkien", 1937));
        hashLibros.Add(10, new Libro("It", "Stephen King", 1986));
        hashLibros.mostrarContenido();

        System.out.println("\nObteniendo dos valores:");
        System.out.println("Libro con llave 3: " + hashLibros.valueOf(3));
        System.out.println("Libro con llave 7: " + hashLibros.valueOf(7));

        hashLibros.Remove(2);
        hashLibros.Remove(5);

        System.out.println("\nDespués de eliminar dos elementos:");
        hashLibros.mostrarContenido();
    }
}