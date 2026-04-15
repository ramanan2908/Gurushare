package APITesting;

public class Pet {

    private int id;
    private Category category;
    private String name;
    private String[] photoUrls;
    private Tag[] tags;
    private String status;

    // Inner class for Category
    public static class Category {
        private int id;
        private String name;

        public int getId() {
            return id;
        }
        public void setId(int id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }
        public void setName(String name) {
            this.name = name;
        }
    }


    // Inner class for Tag
    public static class Tag {
        private int id;
        private String name;

        public int getId() {
            return id;
        }
        public void setId(int id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }
        public void setName(String name) {
            this.name = name;
        }
    }


    // Getters and Setters for Pet
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public Category getCategory() {
        return category;
    }
    public void setCategory(Category category) {
        this.category = category;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String[] getPhotoUrls() {
        return photoUrls;
    }
    public void setPhotoUrls(String[] photoUrls) {
        this.photoUrls = photoUrls;
    }

    public Tag[] getTags() {
        return tags;
    }
    public void setTags(Tag[] tags) {
        this.tags = tags;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}


//class dataobject{
//    private int year;
//    private int price;
//    private String cpu_model;
//    private String Hard_disk_size;
//
//    public dataobject(){
//
//    }
//    public dataobject(int year, int price, String cpu_model,
//                      String Hard_disk_size){
//        this.year = year;
//        this.price = price;
//        this.cpu_model = cpu_model;
//        this.Hard_disk_size = Hard_disk_size;
//    }
//    public int getYear(){
//        return this.year;
//    }
//    public void setYear(int year){
//        this.year = year;
//    }
//
//    public int getPrice(){
//        return this.price;
//    }
//    public void setPrice(int price){
//        this.price = price;
//    }
//
//    public String getCpu_Model(){
//        return this.cpu_model;
//    }
//    public void setCpu_model(String cpu_model){
//        this.cpu_model = cpu_model;
//    }
//
//    public String getHard_disk_size(){
//        return this.Hard_disk_size;
//    }
//    public void setHard_disk_size(String Hard_disk_size){
//        this.Hard_disk_size = Hard_disk_size;
//    }
//}
//public class Objects {
//
//    private String name;
//
//}
