package com.example.springdatabasicdemo.infrastructure.init;

import com.example.springdatabasicdemo.application.service.*;
import com.example.springdatabasicdemo.domain.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Компонент инициализации данных
 * Заполняет базу данных тестовыми данными при запуске приложения
 */
@Component
public class CommandLineRunnerImpl implements CommandLineRunner {

    @Autowired
    private ProductService<Integer> productService;
    
    @Autowired
    private CategoryService<Integer> categoryService;
    
    @Autowired
    private SupplierService<Integer> supplierService;
    
    @Autowired
    private CustomerService<Integer> customerService;
    
    @Autowired
    private CustomerProfileService<Integer> customerProfileService;

    @Override
    public void run(String... args) throws Exception {
        seedData();
    }

    /**
     * Выводит все данные из БД в консоль
     */
    private void printAll() {
        System.out.println("\n=== ТОВАРЫ ===");
        for (Object productDto : productService.getAll()) {
            System.out.println(productDto);
        }
        
        System.out.println("\n=== КАТЕГОРИИ ===");
        for (Object categoryDto : categoryService.getAll()) {
            System.out.println(categoryDto);
        }
        
        System.out.println("\n=== ПОСТАВЩИКИ ===");
        for (Object supplierDto : supplierService.getAll()) {
            System.out.println(supplierDto);
        }
        
        System.out.println("\n=== КЛИЕНТЫ ===");
        for (Object customerDto : customerService.getAll()) {
            System.out.println(customerDto);
        }
        
        System.out.println("\n=== ПРОФИЛИ КЛИЕНТОВ ===");
        for (Object profileDto : customerProfileService.getAll()) {
            System.out.println(profileDto);
        }
        
        System.out.println();
    }

    /**
     * Добавляет поставщиков в БД
     */
    public void addSuppliersIntoDB() {
        List<SupplierDto> supplierDtos = new ArrayList<>();

        supplierDtos.add(new SupplierDto("TechCorp", "John Smith", LocalDate.of(2020, 3, 15)));
        supplierDtos.add(new SupplierDto("ElectronicsPlus", "Maria Garcia", LocalDate.of(2019, 7, 22)));
        supplierDtos.add(new SupplierDto("GlobalTech", "David Johnson", LocalDate.of(2021, 1, 10)));
        supplierDtos.add(new SupplierDto("SmartSolutions", "Anna Wilson", LocalDate.of(2020, 11, 5)));
        supplierDtos.add(new SupplierDto("DigitalWorld", "Michael Brown", LocalDate.of(2022, 4, 18)));
        supplierDtos.add(new SupplierDto("InnovationLabs", "Sarah Davis", LocalDate.of(2021, 9, 30)));
        supplierDtos.add(new SupplierDto("FutureTech", "Robert Miller", LocalDate.of(2020, 6, 12)));
        supplierDtos.add(new SupplierDto("TechInnovation", "Lisa Anderson", LocalDate.of(2022, 2, 25)));
        supplierDtos.add(new SupplierDto("DigitalSolutions", "James Taylor", LocalDate.of(2021, 5, 8)));
        supplierDtos.add(new SupplierDto("SmartTech", "Emily White", LocalDate.of(2020, 12, 3)));
        supplierDtos.add(new SupplierDto("TechPro", "Christopher Lee", LocalDate.of(2022, 8, 14)));
        supplierDtos.add(new SupplierDto("InnovationCorp", "Amanda Clark", LocalDate.of(2021, 3, 20)));
        supplierDtos.add(new SupplierDto("DigitalCorp", "Daniel Hall", LocalDate.of(2020, 10, 7)));
        supplierDtos.add(new SupplierDto("TechSolutions", "Jessica Moore", LocalDate.of(2022, 1, 16)));
        supplierDtos.add(new SupplierDto("SmartInnovation", "Matthew Lewis", LocalDate.of(2021, 7, 29)));

        for (SupplierDto s : supplierDtos) {
            s = supplierService.register(s);
        }
    }

    /**
     * Получает поставщика по ID
     */
    public SupplierDto pickUpSupplierDto(int id) {
        return supplierService.findSupplier(id).get();
    }

    /**
     * Добавляет категории в БД
     */
    public void addCategoriesIntoDB() {
        List<CategoryDto> categoryDtos = new ArrayList<>();

        categoryDtos.add(new CategoryDto("Электроника", "Компьютеры, телефоны, планшеты и другие электронные устройства"));
        categoryDtos.add(new CategoryDto("Одежда", "Мужская, женская и детская одежда различных стилей"));
        categoryDtos.add(new CategoryDto("Книги", "Художественная и учебная литература, справочники"));
        categoryDtos.add(new CategoryDto("Спорт", "Спортивное оборудование, одежда и аксессуары"));
        categoryDtos.add(new CategoryDto("Дом и сад", "Мебель, декор, садовые инструменты и растения"));

        for (CategoryDto c : categoryDtos) {
            c = categoryService.register(c);
        }
    }

    /**
     * Получает категорию по ID
     */
    public CategoryDto pickUpCategoryDto(int id) {
        return categoryService.findCategory(id).get();
    }

    /**
     * Добавляет товары в БД
     */
    public void addProductsIntoDB() {
        List<ProductDto> productDtos = new ArrayList<>();

        Set<SupplierDto> supplierGroup = new HashSet<>();
        supplierGroup.add(pickUpSupplierDto(1));
        supplierGroup.add(pickUpSupplierDto(3));
        productDtos.add(new ProductDto("iPhone 15 Pro", "Современный смартфон с мощным процессором", 
                new BigDecimal("999.99"), 50, 4.8, pickUpCategoryDto(1), supplierGroup));

        supplierGroup = new HashSet<>();
        supplierGroup.add(pickUpSupplierDto(2));
        supplierGroup.add(pickUpSupplierDto(4));
        productDtos.add(new ProductDto("MacBook Air M2", "Легкий ноутбук с длительным временем работы", 
                new BigDecimal("1299.99"), 30, 4.9, pickUpCategoryDto(1), supplierGroup));

        supplierGroup = new HashSet<>();
        supplierGroup.add(pickUpSupplierDto(5));
        supplierGroup.add(pickUpSupplierDto(7));
        productDtos.add(new ProductDto("Nike Air Max", "Удобные кроссовки для спорта", 
                new BigDecimal("120.00"), 100, 4.5, pickUpCategoryDto(4), supplierGroup));

        supplierGroup = new HashSet<>();
        supplierGroup.add(pickUpSupplierDto(6));
        supplierGroup.add(pickUpSupplierDto(8));
        productDtos.add(new ProductDto("Джинсы Levi's", "Классические джинсы из качественного денима", 
                new BigDecimal("80.00"), 75, 4.3, pickUpCategoryDto(2), supplierGroup));

        supplierGroup = new HashSet<>();
        supplierGroup.add(pickUpSupplierDto(9));
        supplierGroup.add(pickUpSupplierDto(10));
        productDtos.add(new ProductDto("Война и мир", "Классический роман Льва Толстого", 
                new BigDecimal("25.00"), 200, 4.7, pickUpCategoryDto(3), supplierGroup));

        supplierGroup = new HashSet<>();
        supplierGroup.add(pickUpSupplierDto(11));
        supplierGroup.add(pickUpSupplierDto(12));
        productDtos.add(new ProductDto("Велосипед Trek", "Горный велосипед для активного отдыха", 
                new BigDecimal("800.00"), 20, 4.6, pickUpCategoryDto(4), supplierGroup));

        supplierGroup = new HashSet<>();
        supplierGroup.add(pickUpSupplierDto(13));
        supplierGroup.add(pickUpSupplierDto(14));
        productDtos.add(new ProductDto("Диван IKEA", "Удобный диван для гостиной", 
                new BigDecimal("600.00"), 15, 4.4, pickUpCategoryDto(5), supplierGroup));

        supplierGroup = new HashSet<>();
        supplierGroup.add(pickUpSupplierDto(15));
        supplierGroup.add(pickUpSupplierDto(1));
        productDtos.add(new ProductDto("Samsung Galaxy S24", "Флагманский смартфон с AI функциями", 
                new BigDecimal("1199.99"), 40, 4.8, pickUpCategoryDto(1), supplierGroup));

        supplierGroup = new HashSet<>();
        supplierGroup.add(pickUpSupplierDto(2));
        supplierGroup.add(pickUpSupplierDto(5));
        productDtos.add(new ProductDto("Футболка Adidas", "Спортивная футболка из дышащей ткани", 
                new BigDecimal("45.00"), 150, 4.2, pickUpCategoryDto(2), supplierGroup));

        for (ProductDto p : productDtos) {
            p = productService.register(p);
        }
    }

    /**
     * Добавляет профили клиентов в БД
     */
    public void addCustomerProfilesIntoDB() {
        List<CustomerProfileDto> profileDtos = new ArrayList<>();

        profileDtos.add(new CustomerProfileDto("alice.smith@example.com", "P@sswOrd1", "(555)-123-4567", "ул. Ленина, 1"));
        profileDtos.add(new CustomerProfileDto("bob.johnson@example.com", "Secur3P@ss", "(555)-987-6543", "пр. Мира, 15"));
        profileDtos.add(new CustomerProfileDto("charlie.brown@example.com", "MyP@ssW0rd", "(555)-246-8013", "ул. Гагарина, 7"));
        profileDtos.add(new CustomerProfileDto("diana.miller@example.com", "Str0ngP@ss", "(555)-135-7924", "пр. Победы, 23"));
        profileDtos.add(new CustomerProfileDto("ethan.davis@example.com", "PasswOrd123", "(555)-864-2097", "ул. Пушкина, 12"));
        profileDtos.add(new CustomerProfileDto("fiona.wilson@example.com", "SecurePass", "(555)-753-1986", "пр. Ленина, 45"));
        profileDtos.add(new CustomerProfileDto("george.taylor@example.com", "MySecurePass", "(555)-642-0875", "ул. Советская, 8"));
        profileDtos.add(new CustomerProfileDto("hannah.anderson@example.com", "P@ssword456", "(555)-531-9764", "пр. Космонавтов, 31"));
        profileDtos.add(new CustomerProfileDto("isaac.thomas@example.com", "SecureP@ss", "(555)-420-8653", "ул. Молодежная, 19"));
        profileDtos.add(new CustomerProfileDto("julia.jackson@example.com", "MyP@sswOrd", "(555)-319-7542", "пр. Строителей, 67"));
        profileDtos.add(new CustomerProfileDto("kevin.white@example.com", "Str0ngPasswOrd", "(555)-098-7654", "ул. Школьная, 3"));
        profileDtos.add(new CustomerProfileDto("linda.harris@example.com", "SecurePass123", "(555)-210-9876", "пр. Центральный, 89"));
        profileDtos.add(new CustomerProfileDto("michael.martin@example.com", "P@ssword789", "(555)-321-0987", "ул. Садовая, 14"));
        profileDtos.add(new CustomerProfileDto("nancy.thompson@example.com", "MyP@ssword", "(555)-432-1098", "пр. Набережная, 56"));
        profileDtos.add(new CustomerProfileDto("oliver.garcia@example.com", "SecureP@ssword", "(555)-543-2109", "ул. Новая, 22"));

        for (CustomerProfileDto p : profileDtos) {
            p = customerProfileService.register(p);
        }
    }

    /**
     * Получает профиль клиента по ID
     */
    public CustomerProfileDto pickUpCustomerProfileDto(int id) {
        return customerProfileService.findCustomerProfile(id).get();
    }

    /**
     * Добавляет клиентов в БД
     */
    public void addCustomersIntoDB() {
        List<CustomerDto> customerDtos = new ArrayList<>();

        customerDtos.add(new CustomerDto("Алексей Петров", LocalDate.of(2023, 1, 15), pickUpCustomerProfileDto(1)));
        customerDtos.add(new CustomerDto("Мария Сидорова", LocalDate.of(2023, 3, 10), pickUpCustomerProfileDto(2)));
        customerDtos.add(new CustomerDto("Дмитрий Козлов", LocalDate.of(2023, 5, 2), pickUpCustomerProfileDto(3)));
        customerDtos.add(new CustomerDto("Анна Волкова", LocalDate.of(2023, 7, 20), pickUpCustomerProfileDto(4)));
        customerDtos.add(new CustomerDto("Сергей Морозов", LocalDate.of(2023, 9, 5), pickUpCustomerProfileDto(5)));
        customerDtos.add(new CustomerDto("Елена Соколова", LocalDate.of(2023, 11, 12), pickUpCustomerProfileDto(6)));
        customerDtos.add(new CustomerDto("Игорь Лебедев", LocalDate.of(2024, 1, 25), pickUpCustomerProfileDto(7)));
        customerDtos.add(new CustomerDto("Ольга Новикова", LocalDate.of(2024, 3, 8), pickUpCustomerProfileDto(8)));
        customerDtos.add(new CustomerDto("Андрей Медведев", LocalDate.of(2024, 5, 1), pickUpCustomerProfileDto(9)));
        customerDtos.add(new CustomerDto("Татьяна Козлова", LocalDate.of(2024, 7, 18), pickUpCustomerProfileDto(10)));
        customerDtos.add(new CustomerDto("Владимир Смирнов", LocalDate.of(2024, 9, 3), pickUpCustomerProfileDto(11)));
        customerDtos.add(new CustomerDto("Наталья Попова", LocalDate.of(2024, 11, 10), pickUpCustomerProfileDto(12)));
        customerDtos.add(new CustomerDto("Павел Васильев", LocalDate.of(2025, 1, 23), pickUpCustomerProfileDto(13)));
        customerDtos.add(new CustomerDto("Ирина Романова", LocalDate.of(2025, 3, 6), pickUpCustomerProfileDto(14)));
        customerDtos.add(new CustomerDto("Александр Орлов", LocalDate.of(2025, 5, 15), pickUpCustomerProfileDto(15)));

        for (CustomerDto c : customerDtos) {
            c = customerService.register(c);
        }
    }

    /**
     * Инициализирует все данные в БД
     */
    private void seedData() {
        addCategoriesIntoDB();
        addSuppliersIntoDB();
        addProductsIntoDB();
        addCustomerProfilesIntoDB();
        addCustomersIntoDB();

        printAll();
    }
}
