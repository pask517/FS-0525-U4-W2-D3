import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[]args){
        List<String>list=new ArrayList<>();
        list.add("Uno");
        list.add("SoloEdUnico");
        list.add("Soldi");
        list.add("Fabbrica");
        list.add("Italia");
        list.add("Montagna");
        list.add("Solitario");

        Stream<String>match=list.stream().filter(element->element.contains("Sol"));
        match.forEach(element-> System.out.println("Elemento: "+element));
       
    }
}