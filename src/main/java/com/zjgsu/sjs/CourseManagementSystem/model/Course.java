package com.zjgsu.sjs.CourseManagementSystem.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "courses",
        indexes = {
                @Index(columnList = "code"),
                @Index(columnList = "title")
        }
)
public class Course {

    // ⭐ 明确指定主键列名是 id
    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private String id;

    @Column(unique = true, nullable = false)
    private String code;

    @Column(nullable = false)
    private String title;

    // ⭐ 如果 Instructor 里有字段名叫 id，这里用 AttributeOverride 改成 instructor_id
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "id", column = @Column(name = "instructor_id"))
            // 如果 Instructor 里还有别的字段需要改列名，可以继续在这里加
            // 例如:
            // @AttributeOverride(name = "name", column = @Column(name = "instructor_name"))
    })
    private Instructor instructor;

    // ⭐ 如果 ScheduleSlot 里没有 id 字段，这里不用改
    // 如果 ScheduleSlot 里也有 id，那也需要像上面一样加 @AttributeOverrides
    @Embedded
    private ScheduleSlot schedule;

    private Integer capacity;

    private Integer enrolled = 0;

    private LocalDateTime createdAt;

    public Course() {
        this.id = UUID.randomUUID().toString();
    }

    @PrePersist
    public void prePersist() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
        if (this.enrolled == null) {
            this.enrolled = 0;
        }
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Instructor getInstructor() { return instructor; }
    public void setInstructor(Instructor instructor) { this.instructor = instructor; }

    public ScheduleSlot getSchedule() { return schedule; }
    public void setSchedule(ScheduleSlot schedule) { this.schedule = schedule; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public Integer getEnrolled() { return enrolled; }
    public void setEnrolled(Integer enrolled) { this.enrolled = enrolled; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
