package sk.umb.pgr3.BreakingBugs.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sk.umb.pgr3.BreakingBugs.dto.TestDto;
import sk.umb.pgr3.BreakingBugs.persistence.TestEntity;
import sk.umb.pgr3.BreakingBugs.persistence.TestRepository;
import sk.umb.pgr3.BreakingBugs.persistence.Vpamati;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

@Service
public class TestService {
    private Logger Logger = LoggerFactory.getLogger(TestService.class);
    // private Vpamati pamat = Vpamati.vratInstanciu();
    @Autowired
    private TestRepository testRepository;

    public List<TestDto> hladajTest(String nazov){
        Logger.trace("hladam test z nazvom: "+ nazov);
        Iterable<TestEntity> testEntities ;
        if(nazov != null){
            testEntities = testRepository.findByNazov(nazov);
        }
        else{
            testEntities = testRepository.findAll();
        }
        List<TestDto> testDtos = new LinkedList<>();
        for(TestEntity testEntity : testEntities){
            testDtos.add(new TestDto(
                    testEntity.getId(),
                    testEntity.getNazov(),
                    testEntity.getPocet(),
                    testEntity.getOpis()
            ));
        }
        return testDtos;
    }

    public Long vytvorTest(TestDto testDto){
        Logger.trace("vytvaram test: "+ testDto);
        TestEntity testEntity = new TestEntity();
        testEntity.setNazov(testDto.nazov());
        testEntity.setOpis(testDto.opis());
        testEntity.setPocet(testDto.pocet());
        testRepository.save(testEntity);
        return testEntity.getId();
    }
    public TestDto citajTest(Long id){
        Logger.trace("citam test: "+ id);
        Optional<TestEntity> testEntityOptional = testRepository.findById(id);
        if(testEntityOptional.isEmpty()){
            throw new RuntimeException("Test id = "+id+" nebol najdeny");
        }
        TestEntity testEntity = testEntityOptional.get();
        TestDto testDto = new TestDto(
                testEntity.getId(),
                testEntity.getNazov(),
                testEntity.getPocet(),
                testEntity.getOpis());
        return testDto;
    }
    public  void zmazTest(Long id){
        Logger.trace("mazem test: "+ id);
        testRepository.deleteById(id);
    }
    public void zmenTest(TestDto testDto){
        Logger.trace("menim test: "+ testDto.id());
        Optional<TestEntity> testEntityOptional = testRepository.findById(testDto.id());
        if(testEntityOptional.isEmpty()){
            throw new RuntimeException("Test id = "+testDto.id()+" nebol najdeny");
        }
        TestEntity testEntity = testEntityOptional.get();
        testEntity.setNazov(testDto.nazov());
        testEntity.setOpis(testDto.opis());
        testEntity.setPocet(testDto.pocet());
        testRepository.save(testEntity);
    }
}
