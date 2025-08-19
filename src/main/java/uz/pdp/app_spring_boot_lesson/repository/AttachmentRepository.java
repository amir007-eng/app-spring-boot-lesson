package uz.pdp.app_spring_boot_lesson.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.app_spring_boot_lesson.entity.Attachment;

public interface AttachmentRepository extends JpaRepository<Attachment,Integer> {

}
