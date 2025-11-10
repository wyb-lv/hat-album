package com.wyb.hat.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Getter
@Setter
public class Album {
    @Id
    @Column(name = "ID", columnDefinition = "CHAR(10)")
    @NotBlank(message = "ID is required")
    @Size(min = 1, max = 10, message = "ID must be between 1 and 10 characters")
    private String id;

    @Column(name = "Name", columnDefinition = "NVARCHAR(50)", nullable = false) //Hibernate
    @NotBlank(message = "Name is required") //Validation
    @Size(min = 5, max = 100, message = "Name must between 5 and 50 characters")
    @Pattern(
            regexp = "^(\\p{Lu}\\p{Ll}+)(\\s\\p{Lu}\\p{Ll}+)*$",
            message = "Mỗi từ phải bắt đầu hoa, chỉ chứa chữ (Unicode), không số/ký tự đặc biệt, không khoảng trắng thừa"
    )
    private String name;

    @Column(name = "Year", nullable = false)
    @NotNull(message = "Year is required")
    @Min(value = 1900, message = "Year must be at least 1900")
    @Max(value = 2030, message = "Year must not exceed 2030")
    private int year;

    @Column(name = "Price", nullable = false)
    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    private double price;

    @Column(name = "Description", columnDefinition = "NVARCHAR(255)")
    private String description;

    //1,n album thuộc về 1 category
    @ManyToOne
    @JoinColumn(name = "Category_ID")
    @NotNull(message = "Category is required")
    private Category category;

    public Album(String id, String name, int year, double price, String description) {
        this.id = id;
        this.name = name;
        this.year = year;
        this.price = price;
        this.description = description;
    }

    @Override
    public String toString() {
        return "Album{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", year=" + year +
                ", price=" + price +
                ", description='" + description + '\'' +
                '}';
    }
}
