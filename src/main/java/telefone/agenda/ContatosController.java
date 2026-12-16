package telefone.agenda;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.kordamp.ikonli.javafx.FontIcon;

import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Type;
import java.net.URL;
import java.util.ArrayList;

public class ContatosController {
    Gson gson = new Gson();
    @FXML
    private VBox listaContatos;

    @FXML
    public void initialize() {
        File arquivo = new File("contatos.json");

        try (FileReader reader = new FileReader(arquivo)) {

            Type tipo = new TypeToken<ArrayList<Contato>>(){}.getType();

            ArrayList<Contato> contatos = gson.fromJson(reader, tipo);
            ArrayList<Contato> favoritos = new ArrayList<>();

            for (Contato c : contatos) {
                if (c.isFavorito()){
                    favoritos.add(c);
                }
                HBox cont = new HBox();
                Label nome = new Label(c.getNome());
                Label telefone  = new Label(c.getTelefoneFormatado());

                Button btnFav = new Button();
                FontIcon iconF = new FontIcon("mdi2h-heart-outline");
                btnFav.setGraphic(iconF);

                Button btnExcluir = new Button();
                FontIcon iconE = new FontIcon("mdi2d-delete");
                btnExcluir.setGraphic(iconE);

            }

        } catch (Exception e) {
            Label erro= new Label("Nenhum contato");
        }
    }



}
