package in.anubhavspring.journalApp.entity;

import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;


@Document(collection = "config_journal_app")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ConfigJournalAppEntity {

    private String key;
    private String value;
}
