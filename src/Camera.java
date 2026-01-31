import java.util.ArrayList;
import java.util.List;

public class Camera {

    private int memory;
    private List<Photo> photos = new ArrayList<>();

    public void takePhoto(Photo photo) {
        if(memory <= 10){
        photos.add(photo);}

    }

    public List<Photo> getPhotos() {
        return photos;
    }

    public static void main(String[] args) {
        Camera camera = new Camera();
        Photo photo = new Photo();

        camera.takePhoto(photo);
        System.out.println(camera.getPhotos().size());
    }
}
