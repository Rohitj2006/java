public class i_fact_function {
    public static int calculateFact( int a){
        if(a == 1 || a == 0)
            return 1;
        int fact = (a*calculateFact(a-1));
    }
}
