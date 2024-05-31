package zus.model.utility;

import zus.model.Korisnik;
import zus.model.Planeta_satelit;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class JDBCUtils {

    public static Connection connection = null;

    public static void connect() {
        Properties properties = new Properties();
        properties.put("user", "root");
        properties.put("password", "");
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/zus", properties);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<Korisnik> selectAllFromKorisnici() {
        List<Korisnik> korisnici = new ArrayList<>();
        String query = "select * from korisnici";
        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                int korisnik_id = resultSet.getInt(1);
                String ime = resultSet.getString(2);
                String prezime = resultSet.getString(3);
                LocalDate datum_rodjenja = resultSet.getDate(4).toLocalDate();
                String email = resultSet.getString(5);
                String adresa = resultSet.getString(6);
                String lozinka = resultSet.getString(7);
                Korisnik korisnik = new Korisnik(korisnik_id, ime, prezime, datum_rodjenja, email, adresa, lozinka);
                korisnici.add(korisnik);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return korisnici;
    }

    public static Korisnik proveriKorisnika(String email, String lozinka){
        String query = "select * from korisnici k where k.email = \"" + email + "\" and k.lozinka = \"" + lozinka + "\"";
        System.out.println(query);
        try{
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            resultSet.next();
            int korisnik_id = resultSet.getInt(1);
            String ime = resultSet.getString(2);
            String prezime = resultSet.getString(3);
            LocalDate datum_rodjenja = resultSet.getDate(4).toLocalDate();
            String email2 = resultSet.getString(5);
            String adresa = resultSet.getString(6);
            String lozinka2 = resultSet.getString(7);
            if(korisnik_id != 0 && ime != null && prezime != null && datum_rodjenja != null && email2 != null && adresa != null && lozinka2 != null ){
                Korisnik korisnik = new Korisnik(korisnik_id, ime, prezime, datum_rodjenja, email2, adresa, lozinka2);
                return korisnik;
            }
            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public static List<Planeta_satelit> proveriPlanetu(){
        List<Planeta_satelit> planete = new ArrayList<>();
        String query =  "SELECT * " +
                "FROM planete_sateliti " +
                "WHERE " +
                "udaljenost_od_zvezde BETWEEN 100 AND 200 " +
                "AND najvisa_temp BETWEEN 250 AND 350 " +
                "AND najniza_temp BETWEEN 150 AND 250 " +
                "AND (najvisa_temp - najniza_temp) <= 120 " +
                "AND procenat_kiseonika BETWEEN 15 AND 25 " +
                "AND uk_procenat BETWEEN 90 AND 99 " +
                "AND visina_g_polja >= 1000 " +
                "AND brzina_orbitiranja BETWEEN 25 AND 35 " +
                "AND broj_umrlih <= 20";
        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                int planeta_satelit_id = resultSet.getInt(1);
                String ime = resultSet.getString(2);
                String tip = resultSet.getString(3);
                int udaljenost_od_zvezde = resultSet.getInt(4);
                int najvisa_temp = resultSet.getInt(5);
                int najniza_temp = resultSet.getInt(6);
                int procenat_kiseonika = resultSet.getInt(7);
                String drugi_gas = resultSet.getString(8);
                int uk_procenat = resultSet.getInt(9);
                int visina_g_polja = resultSet.getInt(10);
                int brzina_orbitiranja = resultSet.getInt(11);
                int broj_umrlih = resultSet.getInt(12);
                Planeta_satelit planetaSatelit = new Planeta_satelit(planeta_satelit_id, ime, tip, udaljenost_od_zvezde,
                        najvisa_temp, najniza_temp, procenat_kiseonika, drugi_gas, uk_procenat, visina_g_polja,
                        brzina_orbitiranja, broj_umrlih);
                planete.add(planetaSatelit);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return planete;

    }


//    public static List<Korisnik> selectFromKorisnici(String ime, String prezime, String yearOfBirth) {
//        List<Person> oldPeople = selectAllFromPerson();
//        Server.SERVER.setPeople(oldPeople);
//        List<Person> people = new ArrayList<>();
//        for (Person oldPerson : oldPeople) {
//            if (yearOfBirth == null || yearOfBirth.length() != 4) {
//                if (oldPerson.getFirstName().toLowerCase().contains(firstName.toLowerCase())
//                        && oldPerson.getLastName().toLowerCase().contains(lastName.toLowerCase()))
//                    people.add(oldPerson);
//                continue;
//            }
//            if (oldPerson.getFirstName().toLowerCase().contains(firstName.toLowerCase())
//                    && oldPerson.getLastName().toLowerCase().contains(lastName.toLowerCase())
//                    && oldPerson.getDateOfBirth().getYear() == Integer.parseInt(yearOfBirth))
//                people.add(oldPerson);
//        }
//        return people;
//    }

    public static void insertIntoKorisnici(String ime, String prezime, LocalDate datum_rodjenja, String email, String adresa, String lozinka) {
        String query = "insert into korisnici (ime, prezime, datum_rodjenja, email, adresa, lozinka)" +
                "values (?, ?, str_to_date(?, '%m/%d/%Y'), ?, ?, ?)";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            connection.setAutoCommit(false);
            statement.setString(1, ime);
            statement.setString(2, prezime);
            statement.setString(3,
                    datum_rodjenja.getMonthValue() + "/" +
                    datum_rodjenja.getDayOfMonth() + "/" + datum_rodjenja.getYear());
            statement.setString(4, email);
            statement.setString(5, adresa);
            statement.setString(6, lozinka);
            statement.executeUpdate();
            connection.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private JDBCUtils() {

    }

    public static List<Planeta_satelit> selectAllFromPlanete() {
        List<Planeta_satelit> planete = new ArrayList<>();
        String query = "select * from planete_sateliti";
        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                int planeta_satelit_id = resultSet.getInt(1);
                String ime = resultSet.getString(2);
                String tip = resultSet.getString(3);
                int udaljenost_od_zvezde = resultSet.getInt(4);
                int najvisa_temp = resultSet.getInt(5);
                int najniza_temp = resultSet.getInt(6);
                int procenat_kiseonika = resultSet.getInt(7);
                String drugi_gas = resultSet.getString(8);
                int uk_procenat = resultSet.getInt(9);
                int visina_g_polja = resultSet.getInt(10);
                int brzina_orbitiranja = resultSet.getInt(11);
                int broj_umrlih = resultSet.getInt(12);
                Planeta_satelit planetaSatelit = new Planeta_satelit(planeta_satelit_id, ime, tip, udaljenost_od_zvezde,
                        najvisa_temp, najniza_temp, procenat_kiseonika, drugi_gas, uk_procenat, visina_g_polja,
                        brzina_orbitiranja, broj_umrlih);
                planete.add(planetaSatelit);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return planete;
    }

}
