import java.io.File;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class App2 {
    public static void main(String[] args){
            //Exercicio 3
        try {

            File arquivo = new File("livros.xml");

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            Document doc = builder.parse(arquivo);

            NodeList livros = doc.getElementsByTagName("livro");

            double somaPrecos = 0;

            String livroMaisCaro = "";
            double maiorPreco = 0;

            for (int i = 0; i < livros.getLength(); i++) {

                Element livro = (Element) livros.item(i);

                String titulo = livro.getElementsByTagName("titulo")
                        .item(0).getTextContent();

                double preco = Double.parseDouble(
                        livro.getElementsByTagName("preco")
                        .item(0).getTextContent());

                somaPrecos += preco;

                if (preco > maiorPreco) {
                    maiorPreco = preco;
                    livroMaisCaro = titulo;
                }
            }

            System.out.println("\nSoma total dos preços: " + somaPrecos);
            System.out.println("Livro mais caro: " + livroMaisCaro);

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}