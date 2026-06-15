package ExceptionHanding;

 class AgeNotFound extends Exception {
    public static void main(String[] args) throws AgeNotFound{
            int age = 15;
            if (age <= 18) {
                throw new AgeNotFound();
            } else {
                System.out.println("valid for voting");
            }

    }
}
