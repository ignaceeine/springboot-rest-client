package sn.codeur.springbootrestclient.runner;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import sn.codeur.springbootrestclient.client.ProductClient;
import sn.codeur.springbootrestclient.dto.ProductDTO;

@Component
@ConditionalOnProperty(name = "demo.runner.enabled", havingValue = "true", matchIfMissing = true)
public class DemoRunner implements CommandLineRunner {

    private final ProductClient productClient;

    public DemoRunner(ProductClient productClient) {
        this.productClient = productClient;
    }

    @Override
    public void run(String... args) {
        try {
            executerDemo();
        } catch (Exception e) {
            System.err.println("[DEMO] Échec de l'appel au service distant : " + e.getMessage());
        }
    }

    private void executerDemo() {
        System.out.println("=== DEMO CRUD via Feign (Cas 3) ===");

        // CREATE
        ProductDTO nouveau = new ProductDTO();
        nouveau.setNom("Clavier mécanique");
        nouveau.setPrix(79.90);
        nouveau.setQuantite(15);

        ProductDTO cree = productClient.create(nouveau);
        System.out.println("[CREATE] id=" + cree.getId() + ", nom=" + cree.getNom());

        // READ
        ProductDTO lu = productClient.getOne(cree.getId());
        System.out.println("[READ]   nom=" + lu.getNom() + ", prix=" + lu.getPrix());

        // READ ALL
        List<ProductDTO> tous = productClient.getAll();
        System.out.println("[READ ALL] nombre de produits en base : " + tous.size());

        // UPDATE
        cree.setPrix(69.90);
        cree.setQuantite(20);
        ProductDTO maj = productClient.update(cree.getId(), cree);
        System.out.println("[UPDATE] nouveau prix=" + maj.getPrix());

        // DELETE
        productClient.delete(cree.getId());
        System.out.println("[DELETE] terminé");

        System.out.println("=== FIN DEMO ===");
        System.out.println("Comparez avec le Cas 1 : ici, aucun HttpEntity, aucun exchange() ni cast de tableau —");
        System.out.println("l'appel ressemble à une simple méthode Java, comme le client SOAP généré.");
    }
}

