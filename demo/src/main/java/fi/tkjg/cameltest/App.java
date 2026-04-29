package fi.tkjg.cameltest;

import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.main.Main;

public class App {

    public static void main(String[] args) throws Exception {
        Main main = new Main();

        main.configure().addRoutesBuilder(new RouteBuilder() {
            @Override
            public void configure() {
                from("timer:tick?period=1000")
                    .log("Camel is running: ${date:now:HH:mm:ss}");
            }
        });

        main.run(args);
    }
}