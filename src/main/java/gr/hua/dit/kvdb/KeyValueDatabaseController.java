package gr.hua.dit.kvdb;

import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping(produces = MediaType.APPLICATION_JSON_VALUE)
public class KeyValueDatabaseController {

    private final ConcurrentHashMap<String, String> database;
    public KeyValueDatabaseController() {
        this.database = new ConcurrentHashMap<>();
    }
    @GetMapping("/")
    public String index(){
        return "Key-value Database!";
    }
    @PostMapping("/kv/{key}")
    public void insert(@PathVariable String key,String value){
        if(this.database.containsKey(key)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"key already exists");
            //throw new IllegalArgumentException("key already exists!");
        }
        this.database.put(key,value);
    }
    @PatchMapping("/key/{key}")
    public String update(@PathVariable String key,String value){
        if(!this.database.containsKey(key)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"key not exists");
            //throw new IllegalArgumentException("key does not exist!");
        }

        String oldvalue =this.database.put(key,value);
        return oldvalue==null ? "<null>":oldvalue;
    }
    @PutMapping("/kv/{key}")
    public String upsert(@PathVariable String key,String value){
        String oldvalue =this.database.put(key,value);
        return oldvalue==null ? "<null>":oldvalue;
    }
    @DeleteMapping("/kv/{key}")
    public String delete(@PathVariable String key){
        String oldvalue =this.database.remove(key);
        return oldvalue==null? "<null>":oldvalue;
    }

    @GetMapping(value = "/kv/{key}")
    public String get(@PathVariable String key){
        String value = this.database.get(key);
        return value==null ? "<null>" : value;
    }
    @GetMapping(value="/kv")
    public String list(){
        Set<String> keyset = this.database.keySet();
        String keys = String.join("\n",keyset);
        return keys;
    }
    @PostConstruct
    public void init(){
        this.database.put("name","Key-Value Database");
        this.database.put("programmer","Jhon Doe");
        this.database.put("version","0.1.0");
    }
}
