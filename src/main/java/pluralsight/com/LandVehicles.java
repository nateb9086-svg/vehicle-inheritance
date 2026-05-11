package pluralsight.com;

public class LandVehicles extends Vehicles{


    protected int numbSeats;
    protected int numbWheels;


    public int getNumbSeats() {
        return numbSeats;
    }

    public void setNumbSeats(int numbSeats) {
        this.numbSeats = numbSeats;
    }

    public int getNumbWheels() {
        return numbWheels;
    }

    public void setNumbWheels(int numbWheels) {
        this.numbWheels = numbWheels;
    }
}
