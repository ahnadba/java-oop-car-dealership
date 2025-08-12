package project.hw4.enums.colors;

public class ColorPalette {
    Color[] colors;

    public ColorPalette(Color[] colors) {
this.colors=colors;

    }
    public Color getColorByName(String colorName) {
        try {
            return Color.valueOf(colorName);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }


}
