package sk.umb.pgr3.BreakingBugs.persistence;

import com.sun.source.tree.ReturnTree;
import sk.umb.pgr3.BreakingBugs.dto.TestDto;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class Vpamati {
    private Map<Long, TestDto> testy = new HashMap<>();
    private AtomicLong idGenerator = new AtomicLong();
    private static Vpamati INSTANCIA;
    private Vpamati(){

    }

    public static Vpamati vratInstanciu(){
        if(INSTANCIA != null){
            return INSTANCIA;
        }
        INSTANCIA = new Vpamati();
        return INSTANCIA;
    }

    public Long vytvorTest(TestDto testDto){
        long id = idGenerator.incrementAndGet();
        testy.put(id, new TestDto(testDto.id(), testDto.nazov(), testDto.pocet(), testDto.opis()));
        return id;
    }
    public TestDto citajTest(Long id){
        return testy.get(id);
    }
    public  void zmazTest(Long id){
        testy.remove(id);
    }
    public void zmenTest(TestDto testDto){
        testy.put(testDto.id(), new TestDto(testDto.id(), testDto.nazov(), testDto.pocet(), testDto.opis()));
    }
}
