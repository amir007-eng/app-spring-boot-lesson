package uz.pdp.app_spring_boot_lesson.entity;

import jakarta.persistence.*;

@Entity
public class AttachmentContent  {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    public AttachmentContent(Integer id, byte[] asosiyContent, Attachment attachment) {
        this.id = id;
        this.asosiyContent = asosiyContent;
        this.attachment = attachment;
    }

    private byte[]  asosiyContent;

     @OneToOne
    private Attachment attachment;  // кАЙСИ файлга тегишли эканлиги

    public AttachmentContent() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public byte[] getAsosiyContent() {
        return asosiyContent;
    }

    public void setAsosiyContent(byte[] asosiyContent) {
        this.asosiyContent = asosiyContent;
    }

    public Attachment getAttachment() {
        return attachment;
    }

    public void setAttachment(Attachment attachment) {
        this.attachment = attachment;
    }
}
