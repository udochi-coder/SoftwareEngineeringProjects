package Diaryapp;
    import java.time.LocalDateTime;
    import java.time.format.DateTimeFormatter;



    public  class Entry{
        private int id;
        private String title;
        private String body;
        private final LocalDateTime dateCreated;


        public Entry(int id, String title, String body, LocalDateTime dateCreated) {
            this.id = id;
            this.title = title;
            this.body = body;
            this.dateCreated=LocalDateTime.now() ;
        }


        public void setId(int id) {
            this.id = id;
        }
        public int getId() {
            return id;
        }
        public void setTitle(String title) {
            this.title = title;
        }
        public String getTitle() {
            return title;
        }
        public void setBody(String body) {
            this.body = body;
        }
        public String getBody() {
            return body;
        }

        private String formatDate(LocalDateTime dateCreated) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm a");
            return dateCreated.format(formatter);
        }
        public String getDateCreated(){
            return formatDate(dateCreated);
        }






    }
