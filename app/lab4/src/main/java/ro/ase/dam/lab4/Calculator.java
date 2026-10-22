package ro.ase.dam.lab4;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

public class Calculator implements Parcelable {
    private String nume;
    private String modelProcesor;
    private String modelPlacaVideo;
    private int memorieRam;
    private int spatiuStocare;

    @Override
    public String toString() {
        return "\nNume: " + nume + "\n" +
                "Procesor: " + modelProcesor + "\n" +
                "Placa video: " + modelPlacaVideo + "\n" +
                "Capacitate Ram: " + memorieRam + " GB\n" +
                "Spatiu Stocare: " + spatiuStocare + " GB";
    }

    public Calculator(String nume, String modelProcesor, String modelPlacaVideo, int memorieRam, int spatiuStocare) {
        this.nume = nume;
        this.modelProcesor = modelProcesor;
        this.modelPlacaVideo = modelPlacaVideo;
        this.memorieRam = memorieRam;
        this.spatiuStocare = spatiuStocare;
    }

    protected Calculator(Parcel in) {
        nume = in.readString();
        modelProcesor = in.readString();
        modelPlacaVideo = in.readString();
        memorieRam = in.readInt();
        spatiuStocare = in.readInt();
    }

    public static final Creator<Calculator> CREATOR = new Creator<Calculator>() {
        @Override
        public Calculator createFromParcel(Parcel in) {
            return new Calculator(in);
        }

        @Override
        public Calculator[] newArray(int size) {
            return new Calculator[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    public String getNume() {
        return nume;
    }

    public String getModelProcesor() {
        return modelProcesor;
    }

    public String getModelPlacaVideo() {
        return modelPlacaVideo;
    }

    public int getMemorieRam() {
        return memorieRam;
    }

    public int getSpatiuStocare() {
        return spatiuStocare;
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.nume);
        dest.writeString(this.modelProcesor);
        dest.writeString(this.modelPlacaVideo);
        dest.writeInt(this.memorieRam);
        dest.writeInt(this.spatiuStocare);
    }
}
