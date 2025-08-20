

import javafx.animation.FadeTransition;
import javafx.animation.Interpolator;
import javafx.animation.ParallelTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.scene.canvas.Canvas;

import javafx.scene.image.Image;
import javafx.util.Duration;


public class SRepresenter extends Application
{
    Canvas canvas1, canvas2;
    private GraphicsContext gc1, gc2;
    javafx.scene.control.Label lblNum1, lblNum2;
    javafx.scene.control.TextField tfNum1, tfNum2;
    javafx.scene.control.Button btnNext, btnPrevious, btnNew;
    protected static String[] couleurBlocs;
    int number1, number2, number3;
    private int unites1, dizaines1, centaines1, unites2, dizaines2, centaines2;
    int step = 1;
    private String[] black = {"Thousand_Block_black.png", "Hundred_Block_black.png", "Ten_Block_black.png", "One_Block_black.png"};
    private String[] blue = {"Thousand_Block_blue.png", "Hundred_Block_blue.png", "Ten_Block_blue.png", "One_Block_blue.png"};
    private String[] green = {"Thousand_Block_green.png", "Hundred_Block_green.png", "Ten_Block_green.png", "One_Block_green.png"};
    private String[] orange = {"Thousand_Block_orange.png", "Hundred_Block_orange.png", "Ten_Block_orange.png", "One_Block_orange.png"};
    private String[] pink = {"Thousand_Block_pink.png", "Hundred_Block_pink.png", "Ten_Block_pink.png", "One_Block_pink.png"};
    private String[] purple = {"Thousand_Block_purple.png", "Hundred_Block_purple.png", "Ten_Block_purple.png", "One_Block_purple.png"};
    private String[] red = {"Thousand_Block_red.png", "Hundred_Block_red.png", "Ten_Block_red.png", "One_Block_red.png"};
    private String[] white = {"Thousand_Block_white.png", "Hundred_Block_white.png", "Ten_Block_white.png", "One_Block_white.png"};
    private String[] yellow = {"Thousand_Block_yellow.png", "Hundred_Block_yellow.png", "Ten_Block_yellow.png", "One_Block_yellow.png"};
    MenuItem itemBlack, itemBlue, itemGreen, itemOrange, itemPink, itemPurple, itemRed, itemWhite, itemYellow,
            itemPickBackColor;
    protected static Image imageMillScaled, imageCentScaled, imageDizScaled, imageUnScaled;
    private javafx.scene.image.Image fxImageCent, fxImageDiz, fxImageUn;
    protected static final int ESPACEMENT = 5;
    protected static final int BLOCS_PAR_LIGNE = 5;
    protected static final int HAUT_PAN_CORRECTION = 45;
    BorderPane root;
    ContextMenu contextMenu;
    StackPane frame1, frame2;

    @Override
    public void start(Stage stage) throws Exception
    {
        canvas1 = new Canvas(1265, 300);
        canvas2 = new Canvas(1265, 280);
        gc1 = canvas1.getGraphicsContext2D();
        gc2 = canvas2.getGraphicsContext2D();
        frame1 = new StackPane(canvas1);
        frame2 = new StackPane(canvas2);
        frame1.setStyle("-fx-border-color: #4682B4;" + "-fx-border-width: 2;" );
        frame2.setStyle("-fx-border-color: #4682B4;" + "-fx-border-width: 2;" );
        VBox panCanvas = new VBox(5, frame1, frame2);
        panCanvas.setBackground(new Background(new BackgroundFill(Color.AZURE, CornerRadii.EMPTY, Insets.EMPTY)));


        panCanvas.setPadding(new Insets(5));
        lblNum1 = new Label("Number 1:");
        lblNum2 = new Label("Number 2:");
        lblNum1.setStyle("-fx-text-fill: white;" + "-fx-font-size:16px;");
        lblNum2.setStyle("-fx-text-fill: white;" + "-fx-font-size:16px;");
        tfNum1 = new TextField();
        tfNum1.setPromptText("Enter a number then and validate");
        tfNum2 = new TextField();
        tfNum2.setPromptText("Enter a number and validate");
        btnNext = new Button("Next");
        btnPrevious = new Button("Previous");
        btnNew = new Button("New");
        HBox panControl = new HBox(5, lblNum1, tfNum1, lblNum2, tfNum2, new Separator(Orientation.VERTICAL),
                btnNext, btnPrevious, btnNew);
        panControl.setAlignment(Pos.CENTER_LEFT);
        panControl.setBackground(new Background(new BackgroundFill(Color.STEELBLUE.darker(), CornerRadii.EMPTY, Insets.EMPTY)));
        panControl.setPadding(new Insets(10));
        tfNum2.setDisable(true);
        btnNext.setDisable(true);
        btnPrevious.setDisable(true);
        setBlocsColor();
        loadImages(couleurBlocs);
        frame1.setBackground(new Background(new BackgroundFill(setBackColor(), CornerRadii.EMPTY, Insets.EMPTY)));
        frame2.setBackground(new Background(new BackgroundFill(setBackColor(), CornerRadii.EMPTY, Insets.EMPTY)));
        setContextMenu();
        root = new BorderPane();
        root.setCenter(panCanvas);
        root.setBottom(panControl);
        Scene scene = new Scene(root, 900, 500);
        stage.setScene(scene);
        stage.setTitle("SRepresentor");
        stage.getIcons().add(new Image(getClass().getResourceAsStream("icons/calculate.png")));        stage.setMaximized(true);
        setOnAction();
        stage.setOnShown(ev -> playStartupAnim(root));
        stage.show();
    }

    private void setBlocsColor()
    {
        String savedColor = ColorPreferences.loadColor();
        switch (savedColor)
        {
            case "black":
                couleurBlocs = black;
                break;
            case "green":
                couleurBlocs = green;
                break;
            case "orange":
                couleurBlocs = orange;
                break;
            case "pink":
                couleurBlocs = pink;
                break;
            case "purple":
                couleurBlocs = purple;
                break;
            case "red":
                couleurBlocs = red;
                break;
            case "white":
                couleurBlocs = white;
                break;
            case "yellow":
                couleurBlocs = yellow;
                break;
            default:
                couleurBlocs = blue;
        }
    }

    protected void loadImages(String[] blocColors)
    {
        int d = 25;

        imageMillScaled = new Image(
                getClass().getResourceAsStream("/blocs/" + blocColors[0]),
                132 + d, 132 + d,
                true,  // preserveRatio
                true   // smooth
        );

        imageCentScaled = new Image(
                getClass().getResourceAsStream("/blocs/" + blocColors[1]),
                103 + d, 103 + d,
                true,
                true
        );

        imageDizScaled = new Image(
                getClass().getResourceAsStream("/blocs/" + blocColors[2]),
                25, 105 + d,
                true,
                true
        );

        imageUnScaled = new Image(
                getClass().getResourceAsStream("/blocs/" + blocColors[3]),
                15, 15,
                true,
                true
        );
        renderAll();
    }

    private void setOnAction()
    {
        tfNum1.setOnAction(e ->
        {
            try
            {
                int n1 = Integer.parseInt(tfNum1.getText());
                if (n1 > 999)
                {
                    new Alert(Alert.AlertType.ERROR, "Number 1 must be less than 1000").showAndWait();
                    return;
                }
                tfNum2.setDisable(false);
                tfNum2.requestFocus();
            } catch (NumberFormatException ex)
            {
                new Alert(Alert.AlertType.ERROR, "Please enter a valid integer for Number 1").showAndWait();
            }
        });

        tfNum2.setOnAction(e ->
        {
            try
            {
                extractDigits();   // calcule number1/2/3 + décompose
                renderAll();
                btnNext.setDisable(false);// <<< dessine dans les canvases
            } catch (NumberFormatException ex)
            {
                new Alert(Alert.AlertType.ERROR, "Please enter a valid integer for Number 2").showAndWait();
            }
        });
        btnNext.setOnAction(e ->
        {
            nextStep();
            btnPrevious.setDisable(false);
            btnPrevious.setDisable(false);
            tfNum1.setDisable(true);
            tfNum2.setDisable(true);
        });
        btnPrevious.setOnAction(e ->
        {
            extractDigits();
            if (step == 3)
            {
                if (dizaines1 < dizaines2) calculFirstStep();
                step = 2;

            } else if (step == 2)
            {
                step = 1;
                btnPrevious.setDisable(true);
                extractDigits();

            }
            btnNext.setDisable(false);

        });
        btnNew.setOnAction(e ->
        {
            centaines1 = 0;
            dizaines1 = 0;
            unites1 = 0;
            centaines2 = 0;
            dizaines2 = 0;
            unites2 = 0;
            renderAll();
            tfNum1.setDisable(false);
            btnNext.setDisable(true);
            btnPrevious.setDisable(true);
            tfNum1.setText("");
            tfNum2.setText("");
            step = 1;

        });
        root.setOnMouseClicked(event ->
        {
            if (event.getButton() == MouseButton.SECONDARY)
            { // clic droit
                contextMenu.show(root, event.getScreenX(), event.getScreenY());
            } else
            {
                contextMenu.hide(); // cacher si clic gauche ailleurs
            }
        });

        itemBlack.setOnAction(e ->
        {
            loadImages(black);
            ColorPreferences.saveColor("black");
        });
        itemBlue.setOnAction(e ->
        {
            loadImages(blue);
            ColorPreferences.saveColor("blue");
        });
        itemGreen.setOnAction(e ->
        {
            loadImages(green);
            ColorPreferences.saveColor("green");
        });
        itemOrange.setOnAction(e ->
        {
            loadImages(orange);
            ColorPreferences.saveColor("orange");
        });

        itemPink.setOnAction(e -> {
            loadImages(pink);
            ColorPreferences.saveColor("pink");
        });
        itemPurple.setOnAction(e -> {
            loadImages(purple);
            ColorPreferences.saveColor("purple");
        });
        itemRed.setOnAction(e -> {
            loadImages(red);
            ColorPreferences.saveColor("red");
        });
        itemWhite.setOnAction(e -> {
            loadImages(white);
            ColorPreferences.saveColor("white");

        });
        itemYellow.setOnAction(e -> {
            loadImages(yellow);
            ColorPreferences.saveColor("yellow");
        });
        itemPickBackColor.setOnAction(e ->
        {
            Color color = pickColor();
            frame1.setBackground(new Background(new BackgroundFill(color, CornerRadii.EMPTY, Insets.EMPTY)));
            frame2.setBackground(new Background(new BackgroundFill(color, CornerRadii.EMPTY, Insets.EMPTY)));
            ColorPreferences.saveBackColor(color);

        });


    }

    private Color pickColor()
    {
        final ColorPicker colorPicker = new ColorPicker(Color.WHITE);

        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Choisir une couleur");

        Button okButton = new Button("OK");
        okButton.setOnAction(e -> dialog.close());

        VBox layout = new VBox(10, colorPicker, okButton);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(10));

        dialog.setScene(new Scene(layout, 250, 150));
        dialog.showAndWait(); // Bloque jusqu’à fermeture

        return colorPicker.getValue(); // Retourne la couleur choisie
    }

    // Appelle ceci après avoir calculé les chiffres (centaines/dizaines/unités)
    private void renderAll()
    {
        // number1 -> canvas1
        drawNumbers(gc1, centaines1, dizaines1, unites1);

        // number2 -> canvas2
        drawNumbers(gc2, centaines2, dizaines2, unites2);
    }

    // Dessine cent/diz/un sur le GraphicsContext donné, en utilisant tes images FX déjà chargées
    private void drawNumbers(GraphicsContext g, int cent, int dec, int un)
    {
        if (g == null) return;

        // Nettoyage du canvas
        double W = g.getCanvas().getWidth();
        double H = g.getCanvas().getHeight();
        g.clearRect(0, 0, W, H);
        // Position de départ (même logique que ton code Swing)
        double startY = 20;
        double startX = (cent != 0) ? 20 : W / 3.0;

        // Largeur nécessaire pour les centaines (5 par ligne)
        double largeurCentaines = 0;
        if (cent > 0 && imageCentScaled != null)
        {
            int blocsParLigneCentaines = 5;
            int blocsLigneCentaines = Math.min(cent, blocsParLigneCentaines);
            largeurCentaines =
                    blocsLigneCentaines * imageCentScaled.getWidth()
                            + Math.max(0, blocsLigneCentaines - 1) * ESPACEMENT;
        }

        // Largeur nécessaire pour les dizaines (10 par ligne)
        double largeurDizaines = 0;
        if (dec > 0 && imageDizScaled != null)
        {
            int blocsParLigneDizaines = 10;
            int blocsLigneDizaines = Math.min(dec, blocsParLigneDizaines);
            largeurDizaines =
                    blocsLigneDizaines * imageDizScaled.getWidth()
                            + Math.max(0, blocsLigneDizaines - 1) * ESPACEMENT;
        }

        // Dessiner : centaines (5/ligne) à gauche
        if (cent > 0 && imageCentScaled != null)
        {
            drawImages(g, cent, startX, startY, imageCentScaled, 5, ESPACEMENT);
        }

        // Dizaines (10/ligne) au milieu, après les centaines
        double xDizaines = startX + largeurCentaines + (largeurCentaines > 0 ? 30 : 0);
        if (dec > 0 && imageDizScaled != null)
        {
            drawImages(g, dec, xDizaines, startY, imageDizScaled, 10, ESPACEMENT);
        }

        // Unités (5/ligne) à droite, après les dizaines
        double xUnites = xDizaines + largeurDizaines + (largeurDizaines > 0 ? 30 : 0);
        if (imageUnScaled != null)
        {
            drawImages(g, un, xUnites, startY, imageUnScaled, 5, ESPACEMENT);
        }

        // Petite bordure
        g.setStroke(Color.LIGHTGRAY);
        g.setLineWidth(1);
        g.strokeRect(0.5, 0.5, W - 1, H - 1);
    }

    // Dessine 'nombreImages' copies d'une image, avec retour à la ligne tous les 'blocsParLigne'
    private void drawImages(GraphicsContext g,
                            int nombreImages,
                            double startX, double startY,
                            javafx.scene.image.Image image,
                            int blocsParLigne,
                            double spacing)
    {
        if (image == null || nombreImages <= 0) return;

        double w = image.getWidth();
        double h = image.getHeight();

        double x = startX;
        double y = startY;

        for (int i = 0; i < nombreImages; i++)
        {
            if (i > 0 && i % blocsParLigne == 0)
            {
                y += h + spacing;
                x = startX;
            }
            g.drawImage(image, x, y);
            x += w + spacing;
        }
    }


    private void extractDigits()
    {
        number1 = Integer.parseInt(tfNum1.getText());
        number2 = Integer.parseInt(tfNum2.getText());

        if (number2 > number1)
        {
            new Alert(Alert.AlertType.ERROR, "Number 1 must be greater than number 2").showAndWait();
            return;
        }
        number3 = number1 - number2;

        // Extraction pour number1
        unites1 = number1 % 10;
        dizaines1 = (number1 / 10) % 10;
        centaines1 = (number1 / 100) % 10;

        // Extraction pour number2
        unites2 = number2 % 10;
        dizaines2 = (number2 / 10) % 10;
        centaines2 = (number2 / 100) % 10;
        renderAll();
    }

    private void nextStep()
    {
        if (step == 1)
        {
            if (unites1 < unites2)
            {
                calculFirstStep();
               /* panelResult.setUn(unites1 + 10 - unites2);
                panelResult.setDec(dizaines1 - 1 - dizaines2);
                panelResult.repaint();*/

            }
            step = 2;
        } else if (step == 2)
        {

            if (dizaines1 < dizaines2)
            {
                centaines1 = centaines1 - 1;
                dizaines1 = dizaines1 + 10;
                renderAll();
                step = 3;
               /* panelResult.setUn(unites1 + 10 - unites2);
                panelResult.setDec(dizaines1 - 1 - dizaines2);
                panelResult.repaint();*/

            }
            btnNext.setDisable(true);
        }


    }

    public void calculFirstStep()
    {
        dizaines1 = dizaines1 - 1;
        unites1 = unites1 + 10;
        renderAll();
    }

    private void setContextMenu()
    {
        contextMenu = new ContextMenu();
        Menu menColors = new Menu("Blocs Color");
        itemBlack = new MenuItem("Black");
        itemBlue = new MenuItem("Blue");
        itemGreen = new MenuItem("Green");
        itemOrange = new MenuItem("Orange");
        itemPink = new MenuItem("Pink");
        itemPurple = new MenuItem("Purple");
        itemRed = new MenuItem("Red");
        itemWhite = new MenuItem("White");
        itemYellow = new MenuItem("Yellow");
        menColors.getItems().addAll(
                itemBlack, itemBlue, itemGreen, itemOrange,
                itemPink, itemPurple, itemRed, itemWhite, itemYellow
        );
        itemPickBackColor = new MenuItem("Backround color");
        contextMenu.getItems().addAll(menColors, itemPickBackColor);


    }


    public static Color setBackColor() {
        String rgb = ColorPreferences.loadBackColor(); // ex: "255,200,100" ou "255,200,100,0.8"
        if (rgb != null && !rgb.isBlank()) {
            String[] parts = rgb.trim().split("\\s*,\\s*");
            try {
                int r = clamp255(Integer.parseInt(parts[0]));
                int g = clamp255(Integer.parseInt(parts[1]));
                int b = clamp255(Integer.parseInt(parts[2]));

                if (parts.length >= 4) {
                    // alpha peut être "0..1" ou "0..255"
                    double a = Double.parseDouble(parts[3]);
                    double opacity = (a > 1.0) ? (a / 255.0) : a;
                    opacity = Math.max(0.0, Math.min(1.0, opacity));
                    return Color.rgb(r, g, b, opacity);
                }
                return Color.rgb(r, g, b);
            } catch (NumberFormatException | ArrayIndexOutOfBoundsException ignored) {
                // tombe sur la valeur par défaut plus bas
            }
        }
        return Color.WHITE; // défaut en cas d’erreur
    }

    private static int clamp255(int v) {
        return Math.max(0, Math.min(255, v));
    }
    private void playStartupAnim(Node n) {
        FadeTransition fade = new FadeTransition(Duration.millis(600), n);
        fade.setFromValue(0);
        fade.setToValue(1);

        TranslateTransition slide = new TranslateTransition(Duration.millis(600), n);
        slide.setFromY(n.getTranslateY()); // 12 défini plus haut
        slide.setToY(0);
        slide.setInterpolator(Interpolator.EASE_OUT);

        new ParallelTransition(fade, slide).play();
    }



    public static void main(String[] args)
    {
        launch(args);
    }
}
