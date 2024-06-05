package zus.model.utility;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import zus.model.*;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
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
        try{
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            if(resultSet.next()) {
                int korisnik_id = resultSet.getInt(1);
                String ime = resultSet.getString(2);
                String prezime = resultSet.getString(3);
                LocalDate datum_rodjenja = resultSet.getDate(4).toLocalDate();
                String email2 = resultSet.getString(5);
                String adresa = resultSet.getString(6);
                String lozinka2 = resultSet.getString(7);
                if (korisnik_id != 0 && ime != null && prezime != null && datum_rodjenja != null && email2 != null && adresa != null && lozinka2 != null) {
                    Korisnik korisnik = new Korisnik(korisnik_id, ime, prezime, datum_rodjenja, email2, adresa, lozinka2);
                    return korisnik;
                }
            }
            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<PlanetaMisija> proveriPlanetu(){
        List<PlanetaMisija> planete = new ArrayList<>();
        String query =  "SELECT * " +
                "FROM planete_sateliti p join misije m on p.planeta_satelit_id = m.planeta_satelit_iid " +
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
                String nazivMisije = resultSet.getString(15);
                PlanetaMisija planetaSatelit = new PlanetaMisija(planeta_satelit_id, ime, tip, udaljenost_od_zvezde,
                        najvisa_temp, najniza_temp, procenat_kiseonika, drugi_gas, uk_procenat, visina_g_polja,
                        brzina_orbitiranja, broj_umrlih,nazivMisije);
                planete.add(planetaSatelit);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return planete;
    }

    public static ObservableList<Stambeni_objekat> prikazStambeniObjekat(int planeta_satelit_id){
        String query = "select * from stambeni_objekti s where s.planeta_satelit_idd = " + planeta_satelit_id;
        ObservableList<Stambeni_objekat> stambeniObjekti = FXCollections.observableArrayList();
        try{
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);

            Stambeni_objekat s;
            while (resultSet.next()){
                int stambeni_objekat_id = resultSet.getInt(1);
                int planeta_satelit_idd = resultSet.getInt(2);
                String naziv = resultSet.getString(3);
                int kapacitet = resultSet.getInt(4);

                s = new Stambeni_objekat(stambeni_objekat_id,planeta_satelit_idd,naziv,kapacitet);
                stambeniObjekti.add(s);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return stambeniObjekti;
    }
    public static ObservableList<Prevoz> prikazPrevoza(int planeta_satelit_id){
        String query = "select * from prevozi s where s.planeta_id = " + planeta_satelit_id;
        ObservableList<Prevoz> prevozi = FXCollections.observableArrayList();
        try{
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);

            Prevoz p;
            while (resultSet.next()){
                int prevozi_id = resultSet.getInt(1);
                int planeta_id = resultSet.getInt(2);
                String prevozno_sredstvo = resultSet.getString(3);
                LocalDate datum = resultSet.getDate(4).toLocalDate();
                LocalTime vreme = resultSet.getTime(5).toLocalTime();

                p = new Prevoz(prevozi_id,planeta_id,prevozno_sredstvo,datum,vreme);
                prevozi.add(p);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return prevozi;
    }

    public static ObservableList<PlanetaObjekatPutovanje> prikazPlanetaObjekatPutovanje(int korisnik_id){
        ObservableList<PlanetaObjekatPutovanje> planeteObjekatiPutovanja = FXCollections.observableArrayList();
        String query = "SELECT ps.ime,s.naziv,p.prevozno_sredstvo,p.datum_polaska,p.vreme " +
                "FROM kupovine k join putovanja p on k.putovanje_id = p.putovanje_id " +
                "join stambeni_objekti s on s.objekat_id = p.stambeni_objekat_idd " +
                "join planete_sateliti ps on ps.planeta_satelit_id = p.destinacija WHERE " +
                "k.korisnik_id = " + korisnik_id;
        try{
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()){
                String naziv_planete = resultSet.getString(1);
                String naziv_objekta = resultSet.getString(2);
                String prevoz = resultSet.getString(3);
                LocalDate datum = resultSet.getDate(4).toLocalDate();
                LocalTime vreme = resultSet.getTime(5).toLocalTime();

                PlanetaObjekatPutovanje pop = new PlanetaObjekatPutovanje(naziv_planete,naziv_objekta,prevoz,datum,vreme);
                planeteObjekatiPutovanja.add(pop);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return planeteObjekatiPutovanja;
    }

    public static int getPutovanjeId(int korisnik_id, int destinacija, int objekat_id, String prevozno_sredstvo, LocalDate datum_polaska,LocalTime vreme){
        int putovanje_id = 0;
        String query = "SELECT * from putovanja p where p.destinacija = " + destinacija +
                " and p.prevozno_sredstvo = \"" + prevozno_sredstvo +
                "\" and p.datum_polaska = \"" + datum_polaska +
                "\" and p.vreme = \"" + vreme +
                "\" and p.korisnik_idd = " + korisnik_id +
                " and p.stambeni_objekat_idd = " + objekat_id;
        try{
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);

            if(resultSet.next()){
                putovanje_id = resultSet.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return putovanje_id;
    }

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
    public static void insertIntoOsoba(int korisnik_id, String ime_osobe, String prezime_osobe, int godine_osobe) {
        String query = "insert into osobe (korisnik_id, ime_osobe, prezime_osobe, godine_osobe) " +
                "values (?, ?, ?, ?)";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            connection.setAutoCommit(false);
            statement.setInt(1,korisnik_id);
            statement.setString(2, ime_osobe);
            statement.setString(3, prezime_osobe);
            statement.setInt(4,godine_osobe);
            statement.executeUpdate();
            connection.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static void insertIntoKupovina(int korisnik_id, int objekat_id, int putovanje_id) {
        String query = "insert into kupovine (korisnik_id, objekat_id,putovanje_id) " +
                "values (?, ?, ?)";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            connection.setAutoCommit(false);
            statement.setInt(1,korisnik_id);
            statement.setInt(2,objekat_id);
            statement.setInt(3,putovanje_id);
            statement.executeUpdate();
            connection.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static void insertIntoPutovanje(int korisnik_idd, int destinacija, int stambeni_objekat_idd, String prevozno_sredstvo,
                                           LocalDate datum_polaska,LocalTime vreme) {
        String query = "insert into putovanja (korisnik_idd, destinacija, stambeni_objekat_idd, prevozno_sredstvo, datum_polaska, vreme) " +
                "values (?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            connection.setAutoCommit(false);
            statement.setInt(1,korisnik_idd);
            statement.setInt(2, destinacija);
            statement.setInt(3, stambeni_objekat_idd);
            statement.setString(4,prevozno_sredstvo);
            statement.setDate(5, Date.valueOf(datum_polaska));
            statement.setTime(6, Time.valueOf(vreme));
            statement.executeUpdate();
            connection.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    private JDBCUtils() {

    }

    public static List<PlanetaSatelit> selectAllFromPlanete() {
        List<PlanetaSatelit> planete = new ArrayList<>();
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
                PlanetaSatelit planetaSatelit = new PlanetaSatelit(planeta_satelit_id, ime, tip, udaljenost_od_zvezde,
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
