package net.example.joural.controlleer;

import net.example.joural.entity.JournalEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryControlller {

 private Map<Long , JournalEntity> journalEntity = new HashMap<>();

 @GetMapping
public List<JournalEntity> getAll(){

return new ArrayList<>(journalEntity.values());
}

@PostMapping
public  String createEntry(@RequestBody JournalEntity entry){
    journalEntity.put(entry.getId(), entry);
   return  "yes";


}


@GetMapping("/id/{id}")
public JournalEntity getJourEntryById(@PathVariable Long id){
    return journalEntity.get(id);

}

    @DeleteMapping("/id/{id}")
    public JournalEntity deleteJourEntryById(@PathVariable Long id){
        return journalEntity.remove(id);

    }




    @PutMapping("/id/{id}")
    public JournalEntity updateJourEntryById(@PathVariable Long id,@RequestBody JournalEntity myentry ){
        return journalEntity.put(id ,  myentry);

    }





}
