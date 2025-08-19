package uz.pdp.app_spring_boot_lesson.controller;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import uz.pdp.app_spring_boot_lesson.entity.Attachment;
import uz.pdp.app_spring_boot_lesson.entity.AttachmentContent;
import uz.pdp.app_spring_boot_lesson.repository.AttachmentContentRepository;
import uz.pdp.app_spring_boot_lesson.repository.AttachmentRepository;

import java.io.IOException;
import java.util.Iterator;
import java.util.Optional;

@RestController
@RequestMapping("/attachment")
public class AttachmentController {
    @Autowired
    AttachmentRepository attachmentRepository;
    @Autowired
    AttachmentContentRepository attachmentContentRepository;


    @PostMapping("/upload")
    public String uplodFile(MultipartHttpServletRequest request) throws IOException {
        Iterator<String> fileNames = request.getFileNames();
        MultipartFile file = request.getFile(fileNames.next());
        if(file !=null){
            // File хакида малумот олиш учун
            String originalFilename = file.getOriginalFilename();
            long size = file.getSize();
            String contentType = file.getContentType();
            Attachment attachment = new Attachment();
            attachment.setFileOriginalName(originalFilename);
            attachment.setSize(size);
            attachment.setContentType(contentType);
            Attachment savedAttchment = attachmentRepository.save(attachment);

            // Файлни Контент(byte[]) saqlaymiz
            AttachmentContent attachmentContent = new AttachmentContent();
            attachmentContent.setAsosiyContent(file.getBytes());
            attachmentContent.setAttachment(savedAttchment);
            attachmentContentRepository.save(attachmentContent);
            return "Fayl saqlandi. ID si:" + savedAttchment.getId() + "4";
        }
        return "Ошибка";
    }
    @GetMapping("/getFile/{id}")
    public void  getFile(@PathVariable Integer id, HttpServletResponse response ){
        Optional<Attachment> optionalAttachment = attachmentRepository.findById(id);
        if (optionalAttachment.isPresent()){
            Attachment attachment = optionalAttachment.get();
            Optional<AttachmentContent> contentOptional = attachmentContentRepository.findByAttachmentId(id);
            if(contentOptional.isPresent()){
                response.setHeader("Content-Disposition", "attachment; filename=\""attachment.getFileOriginalName()+"\");
            }


        }


    }

}
