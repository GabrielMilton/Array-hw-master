public class Library {

    public String owner = "Gabriel";
    public Book[] allBooks;
    public static void main(String[] args) {
        //TODO: Make an instance of the main class
        Library read = new Library();
    }

    public Library(){
        int Randomrating;//hello
        Randomrating = (int)(Math.random()*10+1);
        System.out.println("Welcome to "+ owner + "'s library!!!!!");

        //TODO: Give the array allBooks a size of 10
        allBooks=new Book[10];

        //TeODO: Fill the array allBooks with reviews with random ratings from 0 to 10 inclusive
        for (int x = 0; x < allBooks.length; x=x+1) {
            allBooks[x] = new Book(9);

            int randomRating = (int) (Math.random() * 11);
            allBooks[x].rating = randomRating;
        }

        //TODO: print all the ratings in the array allBooks
        for(int x=0; x<allBooks.length; x=x+1){
            allBooks[x].print();
        }

        //TODO: Call the method averageRating
        averageRating();
    }

    public void averageRating(){
        //TODO: calculate the average rating from the array allBooks and print it
        double totalsum = 0;
        for(int a = 0; a <allBooks.length; a = a +1){
            totalsum = totalsum + allBooks[a].rating;
        }
        System.out.println("Average rating: " + totalsum/allBooks.length);
       }
    }


