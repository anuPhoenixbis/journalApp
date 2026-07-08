package in.anubhavspring.journalApp.entity;

import lombok.*;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "config_journal_app")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ConfigJournalAppEntity {

    private String key;
    private String value;
}
