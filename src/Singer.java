public class Singer extends Person {

    private String bandName;

    public Singer(String bandName) {
        this.bandName = bandName;
    }

    public Singer(String name, String designation, String bandName) {
        super(name, designation);
        this.bandName = bandName;
    }

    public String getBandName() {
        return bandName;
    }

    public void setBandName(String bandName) {
        this.bandName = bandName;
    }

    public String singing() {
        return "singing in the band " + bandName;
    }

    public String playGuitar() {
        return "playing guitar in the band " + bandName;
    }

    @Override
    public String toString() {
        return super.toString() + "\nbandName: " + bandName;
    }
}
