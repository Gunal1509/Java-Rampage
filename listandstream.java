import java.util.List;

public class listandstream {
    public static void main(String[] args)
    {
        List<String> names=List.of("gunal","dhana","siva","kanchana","latha");
        
        List<String> res=names.stream()
    .map(name ->
         name.toUpperCase()
     )
     .toList();
     System.err.println(res);
    }
    
}
