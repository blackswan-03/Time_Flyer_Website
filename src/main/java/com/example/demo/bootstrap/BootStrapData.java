package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Product;
import com.example.demo.repositories.InhousePartRepository;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final InhousePartRepository inhousePartRepository;
    private final OutsourcedPartRepository outsourcedPartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, InhousePartRepository inhousePartRepository, OutsourcedPartRepository outsourcedPartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.inhousePartRepository = inhousePartRepository;
        this.outsourcedPartRepository = outsourcedPartRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        // conditional to prevent duplicate part entries on startup
        if (partRepository.count() == 0) {

            // Creating and saving the default part types
            // movement
            OutsourcedPart movement = new OutsourcedPart();
            movement.setCompanyName("Seiko");
            movement.setName("Movement");
            movement.setInv(15);
            movement.setMinInv(10);
            movement.setMaxInv(100);
            movement.setPrice(40.0);
            outsourcedPartRepository.save(movement);

            // face
            InhousePart face = new InhousePart();
            face.setName("Watch Face");
            face.setInv(50);
            face.setMinInv(20);
            face.setMaxInv(150);
            face.setPrice(20.00);
            face.setPartId(615);
            inhousePartRepository.save(face);

            // screen
            OutsourcedPart screen = new OutsourcedPart();
            screen.setCompanyName("Casio");
            screen.setName("LCD Screen");
            screen.setInv(38);
            screen.setMinInv(5);
            screen.setMaxInv(75);
            screen.setPrice(17.50);
            outsourcedPartRepository.save(screen);

            // casing
            InhousePart casing = new InhousePart();
            casing.setName("Casing");
            casing.setInv(150);
            casing.setMinInv(25);
            casing.setMaxInv(200);
            casing.setPrice(15.00);
            casing.setPartId(352);
            inhousePartRepository.save(casing);

            // strap
            InhousePart strap = new InhousePart();
            strap.setName("Wrist Strap");
            strap.setInv(180);
            strap.setMinInv(30);
            strap.setMaxInv(300);
            strap.setPrice(10.00);
            strap.setPartId(467);
            inhousePartRepository.save(strap);
        }

        // conditional to prevent duplicate watch entries on startup
        if (productRepository.count() == 0) {

            // Creating and saving the default watch types
            // manual
            Product manual = new Product("Manual", 49.99, 15);
            productRepository.save(manual);

            // automatic
            Product automatic = new Product("Automatic", 59.99, 12);
            productRepository.save(automatic);

            // quartz
            Product quartz = new Product("Quartz", 34.99, 27);
            productRepository.save(quartz);

            // digital
            Product digital = new Product("Digital", 24.99, 34);
            productRepository.save(digital);

            // radio
            Product radio = new Product("Radio-Controlled", 64.99, 8);
            productRepository.save(radio);
        }

        // print the complete list of products and parts to the console on startup
        System.out.println("Started in Bootstrap");
        System.out.println("Number of Watches: " + productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts: " + partRepository.count());
        System.out.println(partRepository.findAll());
    }
}
