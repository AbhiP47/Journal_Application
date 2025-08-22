package com.project.journalApp.service;

import com.project.journalApp.entity.JournalEntry;
import com.project.journalApp.entity.User;
import com.project.journalApp.repository.JournalEntryRepo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class JournalEntryService {

    @Autowired
    JournalEntryRepo journalEntryRepo;
    @Autowired
    UserService userService;

    @Transactional
    public void save (JournalEntry journalEntry , String userName)
    {
       try{
           journalEntry.setDate(LocalDateTime.now());
           User user = userService.findByUserName(userName);
           JournalEntry saved =  journalEntryRepo.save(journalEntry);
           user.getJournalEntries().add(saved);
           userService.saveUser(user);
       }
       catch(Exception e)
       {
           System.out.println(e);
           throw new RuntimeException("an error has occured while saving the entry ",e);
       }
    }
    public void save(JournalEntry journalEntry)
    {
        journalEntryRepo.save(journalEntry);
    }


    public List<JournalEntry> findAll() {
       return  journalEntryRepo.findAll();
    }

    public Optional<JournalEntry> findById(ObjectId id) {
        return journalEntryRepo.findById(id);
    }

    public void deleteById(ObjectId myId , String userName) {
        User user = userService.findByUserName(userName);
        boolean removed = user.getJournalEntries().removeIf(x-> x.getId().equals(myId));
        if(removed)
        {
            journalEntryRepo.deleteById(myId);
            userService.saveUser(user);
        }

    }

}
