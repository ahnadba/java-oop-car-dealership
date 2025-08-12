package project.hw4.enums.colors;

public class ColorPaletteTest {
    public static void main(String[] args) {

        Color[] colorArray = Color.values();

        ColorPalette palette = new ColorPalette(colorArray);


        for (Color color : colorArray) {
            Color foundColor = palette.getColorByName(color.name());
            if (foundColor != null) {
                System.out.println(foundColor);
            }
            else {
                System.out.println("Color not found: " + color.name());
            }
        }
    }
}
