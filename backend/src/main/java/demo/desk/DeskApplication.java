package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Service hours Dutch journey","Localization tester west","Service information","Draft","LANG-17",LocalDate.now().plusDays(2),"One Dutch page link drops to the default language.",1,3));
  repo.insert("2",new DeskRecord.Input("Catalogue French help links","Localization tester desk","Support forms","Reviewing","LANG-18",LocalDate.now().plusDays(6),"Two links bypass the French help pages.",2,4));
  repo.insert("3",new DeskRecord.Input("Research guidance locale path","Localization tester north","Knowledge pages","Cleared","LANG-19",LocalDate.now().plusDays(10),"All three locale paths were confirmed.",0,3));
  repo.insert("4",new DeskRecord.Input("Public service contact journey","Localization tester west","Service information","Draft","LANG-21",LocalDate.now().plusDays(14),"One service link falls back without notice.",1,2));
  repo.insert("5",new DeskRecord.Input("Workshop support form path","Localization tester desk","Support forms","Reviewing","LANG-22",LocalDate.now().plusDays(18),"Two support form links changed the selected language.",2,3));
  repo.insert("6",new DeskRecord.Input("Research help page locator","Localization tester north","Knowledge pages","Cleared","LANG-23",LocalDate.now().plusDays(22),"All four sample help transitions worked.",0,4));
  }};
 }
}
