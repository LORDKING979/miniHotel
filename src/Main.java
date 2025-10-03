
import Service.basket.BasketService;
import Service.basket.BasketServiceImpl;
import Service.room.RoomService;
import Service.room.RoomServiceImpl;
import Service.user.UserService;
import Service.user.UserServiceImpl;
import model.Basket;
import model.Rooms;
import model.User;

import java.time.LocalDateTime;
import java.util.*;

import static Repostory.BasketRepository.basketList;
import static Repostory.CallsToAdmin.callsToAdmin;
import static Repostory.RoomRepository.roomList;
import static Repostory.UserRepository.userList;

import static model.role.Role.ADMIN;
import static model.role.Role.USER;

public class Main {
    static UserService userService = new UserServiceImpl();
    static RoomService roomService = new RoomServiceImpl();
    static BasketService basketService = new BasketServiceImpl();
    static Scanner scannerStr=new Scanner(System.in);
    static Scanner scannerInt=new Scanner(System.in);
    static Scanner scannerDouble=new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("""
                Rollar:
                       Admin:xona yarata oladi,uni tahrirlaydi ,o'chiradi;userni boshqaradi tahrirlaydi o'chiradi, murjatlarini o'qiydi,userni xonasini bo'shatadi!;
                       User:xona sotib oladi;adminga murojat qila oladi!
                
                """);
        User user1 = new User("Husan", "919082209", "xurramov_32", "xurramov@gmail.com", 100000000d, USER,true);
        userService.add(user1);

        User user2 = new User("Muhammad", "99 151 68 82", "Muhammad_98", "l7316090@gmail.com", 10000000000d, ADMIN,true);
        userService.add(user2);

        int act = 1;
        while (act != 0) {
            System.out.println("1 signIn\t 2 signUp\t 3 exit");
            act = scannerInt.nextInt();
            switch (act) {
                case 1 -> {
                    User user = signIn();
                    if (user != null) {
                        checkRole(user);
                    } else {
                        System.out.println("this user is not signUp");
                    }
                }


                case 2 -> {
                    signUp();
                }
                case 3 -> {
                    act = 0;
                }
            }
        }
    }
    private static void signUp() {
        System.out.println("enter your name");
        String name = scannerStr.next();
        System.out.println("enter your (+998)");
        String phoneNumber = scannerStr.next();
        System.out.println("enter your Password");
        String password = scannerStr.next();
        System.out.println("enter your email");
        String email = scannerStr.next();
        System.out.println("enter your balance");
        double balance = scannerDouble.nextDouble();
        User user = new User(name, phoneNumber, password, email, balance, USER,true);
        userService.add(user);
    }
    private static void checkRole(User user) {
        if (user.getRole().equals(ADMIN)) {
            adminPanel();
        }else{
            userPanel(user);
        }
    }

    private static void userPanel(User user) {
        boolean act = true;
        for (; act; ) {
            if (!user.getEndTime()) {
                System.out.println("kechirasiz! vaqt tugadi qayta to'lov qiling!");
                user.setEndTime(true);
            } else {
                System.out.println("""
                        \n ___USER MENU___
                        1.xona tanlash
                        2.admin ga murojat qilish
                        0.hisobdan chiqish                  
                        """);
                int act1 = scannerInt.nextInt();
                switch (act1) {
                    case 1 -> {
                        for (User userName : userList) {
                            if (userName.getName().equals(user.getName())) {//user idsni topish uchun
                                for (Rooms room:roomList) {
                                    System.out.println(room);
                                }
                                System.out.print("xona raqamini kiritng:");
                                int num = scannerInt.nextInt();
                                for (Rooms roomNum : roomList) {
                                    if (roomNum.getNumber() == (num)) {//room idsini topish uchun
                                        if (roomNum.getBron().equals(false)) {
                                            LocalDateTime now = LocalDateTime.now();

                                            System.out.println("qancha oyga sotib olmochisiz! oyiga "+roomNum.getPrice()+"$ ");
                                            int month = scannerInt.nextInt();
                                            LocalDateTime monthLater = now.plusMonths(month);
                                            Long count = (long) (roomNum.getPrice() * month);
                                            System.out.println("sizdan " + count + "$ bo'ldi");
                                            if (user.getBalance() - count > 0) {
                                                Double newBalance = user.getBalance() - count;
                                                user.setBalance(newBalance);
                                                Basket basket = new Basket(user.getId(), roomNum.getId(), now, monthLater);
                                                basketService.add(basket);
                                                System.out.println("siz xonadasiz!");
                                                roomNum.setBron(true);
                                            } else {
                                                System.out.println("mablag' yetarli emas!");
                                            }
                                        } else {
                                            System.out.println("bu xona band!");
                                        }

                                    }
                                }
                            }
                        }
                    }
                    case 2 -> {
                        System.out.print("murojatingizni yozing:");
                        System.out.println("diqqat joy tashmoqchi bo'lsangiz '_' dan foydalaning");
                        String call = scannerStr.next();
                        UserServiceImpl userService1 = new UserServiceImpl();
                        userService1.call(user.getName(), call);
                        System.out.println("murojatingiz qabul qilindi");
                    }
                    case 0 -> act = false;
                }
            }
        }
    }

    private static void adminPanel() {
        Boolean act=true;
        for (;act;) {
            System.out.println("""
                    \n ---ADMIN MENU---
                    1.create rooms
                    2.check users
                    3.check baskets
                    0.log out
                    """);
              int act1= scannerInt.nextInt();
              switch(act1){
                  case 1->createRooms();
                  case 2->checkUsers();
                  case 3->checkBaskets();
                  case 0->act=false;
              }
        }
    }

    private static void checkBaskets() {
        boolean act=true;
        for (;act;) {
            for (Basket basket:basketList) {
                UUID userId=basket.getUserid();
                UUID roomId=basket.getRoomsid();
                int number = 0;
                String name = null;
                for (User user:userList) {
                    if(user.getId().equals(userId)){
                        name=user.getName();
                    }
                }
                for (Rooms room:roomList) {
                    if(room.getId().equals(roomId)){
                        number=room.getNumber();
                    }
                }
                System.out.println(name+":"+number+"-xona olingan vaqt:"+basket.getCreateBronTime()+
                        " oxirgi vaqt:"+basket.getEndBronTime());
            }
            System.out.println("1.xonani olish\t0.chiqish");
            int act1= scannerInt.nextInt();
            switch(act1){
                case 1->{
                    System.out.print("ismini kiritng:");
                    String name=scannerStr.next();
                    UUID userId=null;
                    for (User user:userList) {
                        if(user.getName().equals(name)){
                            userId=user.getId();
                            user.setEndTime(false);
                        }
                    }
                    for (Basket basket : new ArrayList<>(basketList)) {
                        if(basket.getUserid().equals(userId)){
                            UUID roomId = basket.getRoomsid();
                            for (Rooms room : roomList) {
                                if (room.getId().equals(roomId)) {
                                    room.setBron(false);
                                }
                            }
                            BasketServiceImpl basketService1 = new BasketServiceImpl();
                            basketService1.delete(basket.getId());
                            System.out.println("xona bo'shatildi");

                        }
                    }

                }
                case 0->act=false;
            }
        }
    }

    private static void checkUsers() {
        Boolean act=true;
        for (;act;) {
            for (User user:userList) {
                System.out.println(user);
            }
            System.out.println("1.foydalanuvchilarni tahrirlash" +
                    "\t2.foydalanuvchilarni o'chirish\t" +
                    "3.murjatlarni o'qish\t0.exit");
            int act1= scannerInt.nextInt();
            switch (act1){
                case 1->{
                    System.out.print("topish uchun ismini  kiriting:");
                    String oldName=scannerStr.next();
                    System.out.println("1.hamasini edit\t" +
                            "2.ismni edit\t3.parolni edit" +
                            "\t4.emailni edit\t5.telefon raqam edit");
                    UserServiceImpl userService1=new UserServiceImpl();
                    int act2= scannerInt.nextInt();
                    switch(act2){
                        case 1->{
                            System.out.print("yangi ismini kiriting:");
                            String newName=scannerStr.next();
                            System.out.print("yangi parolini kiritng:");
                            String newPassword= scannerStr.next();
                            System.out.print("yangi emailni kiriting:");
                            String newEmail= scannerStr.next();
                            System.out.print("yangi telefon raqamini kiriting:");
                            String newPhone= scannerStr.next();
                            if(userService1.editAll(oldName,newName,newPassword,newEmail,newPhone)){
                                System.out.println("tahrirlandi!");
                            }else{
                                System.out.println("tahrirlanmadi!");
                            }
                        }case 2->{
                            System.out.print("yangi ismini kiriting:");
                            String newName=scannerStr.next();
                            if(userService1.editName(oldName,newName)){
                                System.out.println("tahrirlandi!");
                            }else{
                                System.out.println("tahrirlanmadi!");
                            }
                        }
                        case 3->{
                            System.out.print("yangi parolni kiriting:");
                            String newPassword=scannerStr.next();
                            if(userService1.editPassword(oldName,newPassword)){
                                System.out.println("tahrirlandi!");
                            }else{
                                System.out.println("tahrirlanmadi!");
                            }
                        }
                        case 4->{
                            System.out.print("yangi emailni kiriting:");
                            String newEmail=scannerStr.next();
                            if(userService1.editEmail(oldName,newEmail)){
                                System.out.println("tahrirlandi!");
                            }else{
                                System.out.println("tahrirlanmadi!");
                            }
                        }
                        case 5->{
                            System.out.print("yangi telefon raqamini kiriting:");
                            String newPhone=scannerStr.next();
                            if(userService1.editPhone(oldName,newPhone)){
                                System.out.println("tahrirlandi!");
                            }else{
                                System.out.println("tahrirlanmadi!");
                            }
                        }
                    }
                }
                case 2->{
                    UserServiceImpl userService1=new UserServiceImpl();
                    System.out.print("topish uchun ismini  kiriting:");
                    String oldName=scannerStr.next();
                    if(userService1.deleteByName(oldName)==1){
                        System.out.println("o'chirildi!");
                    }else{
                        System.out.println("o'chirilmadi!");
                    }
                }
                case 3->{
                    for (Map.Entry<String,String> entry:callsToAdmin.entrySet()) {
                        System.out.println("ism:"+entry.getKey()+" \tmurojat:"+entry.getValue());
                    }
                }
                case 0->act=false;
            }
        }
    }

    private static void createRooms() {
        Boolean act=true;
        for (;act;) {
            for (Rooms room:roomList) {
                System.out.println(room);
            }
            System.out.println("1.add\t2.edit\t3.delete\t0.exit");
            int act1= scannerInt.nextInt();
            switch(act1){
                case 1->{
                    System.out.print("xona o'lchamini kiriting:");
                    Long size=scannerInt.nextLong();
                    System.out.println("xona komfortmi?  komfort=true;  komfortmas=false");
                    Boolean comfort=scannerStr.nextBoolean();
                    System.out.print("xona narxini kiriting:");
                    Double price=scannerDouble.nextDouble();
                    Boolean bron=false;
                    Rooms room=new Rooms(size,price,comfort,bron);
                    if(roomService.add(room)==1){
                        System.out.println("qo'shildi");
                    }else {
                        System.out.println("qo'shilmadi");
                    }
                }case 2->{
                    System.out.print("topish uchun xona raqamini kriting:");
                    int number=scannerInt.nextInt();
                    System.out.print("xonani yangi narxini kiriting:");
                    Double newPrice= scannerDouble.nextDouble();
                    RoomServiceImpl roomService1=new RoomServiceImpl();
                    if(roomService1.editRoom(number,newPrice)==1){
                        System.out.println("tahrirlandi");
                    }else{
                        System.out.println("tahrirlanmadi");
                    }
                }
                case 3->{
                    System.out.print("topish uchun xona raqamini kriting:");
                    int number=scannerInt.nextInt();
                    RoomServiceImpl roomService1=new RoomServiceImpl();
                    if(roomService1.deleteByNumber(number)==1){
                        System.out.println("O'chirildi!");
                    }else{
                        System.out.println("o'chirlmadi!");
                    }
                }
                case 0->act=false;
            }
        }
    }

    private static User signIn () {
        System.out.println("enter your name");
        String name = scannerStr.next();
        System.out.println("enter your Password");
        String password = scannerStr.next();
        return userService.signIn(name, password);
    }
}