import core.Orchestration;
import core.Server;

import java.awt.Desktop;
import java.net.URI;
import java.util.Arrays;

public class Main {
    private static final int PORT = 8080;

    public static void main(String[] args) throws Exception {
        System.out.println("Starting Server through Main ");
        new Server(new Orchestration()).start(PORT);

        String url = "http://localhost:" + PORT;
        boolean noBrowser = Arrays.asList(args).contains("--no-browser");
        if (!noBrowser && Desktop.isDesktopSupported()
                && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
            try {
                ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", "start msedge --app=http://localhost:8080/");
                Process process = pb.start();
               // Desktop.getDesktop().browse(URI.create(url));
                return;
            } catch (Exception e) {
                System.err.println("Could not open the browser automatically: " + e.getMessage());
            }
        }
        System.out.println("Open " + url + " in your browser");
    }
}