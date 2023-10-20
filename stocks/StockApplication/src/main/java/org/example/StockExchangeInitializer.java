package org.example;

// other imports...

import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;

import java.io.FileNotFoundException;
import java.io.InputStream;

public class StockExchangeInitializer {

    // Change the parameter from String to InputStream
    public StockList loadYamlData(InputStream yamlStream) throws FileNotFoundException {
        if (yamlStream == null) {
            throw new FileNotFoundException("YAML file not provided");
        }

        Yaml yaml = new Yaml(new Constructor(StockList.class));
        // Load YAML data from the provided InputStream
        return yaml.load(yamlStream);
    }
}
