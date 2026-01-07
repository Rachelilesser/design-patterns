public class Pizza {
    private SizePizza size;
    private int NumofPeaces;
    private String basis;
    private String sauce;
    private Extras extras;

    public SizePizza getSize() {
        return size;
    }

    public int getNumofPeaces() {
        return NumofPeaces;
    }

    public String getBasis() {
        return basis;
    }

    public String getSauce() {
        return sauce;
    }

    public Extras getExtras() {
        return extras;
    }

    public void setSize(SizePizza size) {
        this.size = size;
    }

    public void setNumofPeaces(int numofPeaces) {
        NumofPeaces = numofPeaces;
    }

    public void setBasis(String basis) {
        this.basis = basis;
    }

    public void setSauce(String sauce) {
        this.sauce = sauce;
    }

    public void setExtras(Extras extras) {
        this.extras = extras;
    }

    @Override
    public String toString() {
        return "Pizza{" +
                "size=" + size +
                ", NumofPeaces=" + NumofPeaces +
                ", basis='" + basis + '\'' +
                ", sauce='" + sauce + '\'' +
                ", extras=" + extras +
                '}';
    }
}
