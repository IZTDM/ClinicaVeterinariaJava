/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinica_vet.control;


import com.mycompany.clinica_vet.model.AnimalDAO;
import java.util.List;

import com.mycompany.clinica_vet.model.ConsultaDAO;
import com.mycompany.clinica_vet.model.Consulta;
import com.mycompany.clinica_vet.model.ClienteDAO;
import com.mycompany.clinica_vet.model.Cliente;
import com.mycompany.clinica_vet.model.Animal;
import com.mycompany.clinica_vet.model.MedicoVeterinarioDAO;
import com.mycompany.clinica_vet.model.MedicoVeterinario;
import com.mycompany.clinica_vet.model.RecepcionistaDAO;
import com.mycompany.clinica_vet.model.Recepcionista;
import com.mycompany.clinica_vet.model.UsuarioDAO;
import com.mycompany.clinica_vet.model.Usuario;
import java.time.LocalDateTime;
import com.mycompany.clinica_vet.view.GenericTableModel;
import javax.swing.JTextField;

/**
 *
 * @author danim
 */
public class Controller {
    static Integer permission_level = -1;
    static Cliente clienteSelecionado;
    static Animal animalSelecionado;
    static Integer consultaIdselecionada;
    static Integer usuarioIdSelecionado;
    private static JTextField clienteSelecionadoTextField = null;
    private static JTextField animalSelecionadoTextField = null;

    
    public static void setTextFields(JTextField cliente,JTextField animal){
        clienteSelecionadoTextField = cliente;
        animalSelecionadoTextField = animal;

    }
    public static List getConsultasF(String diagnostico){
        return ConsultaDAO.getInstance().retrieveConsultaD(diagnostico);
    }
    public static List getConsultasF(){
        return ConsultaDAO.getInstance().retrieveFeitas();
    }
    public static List getConsultasByAnimalId(Integer id){
        return ConsultaDAO.getInstance().retrieveByAnimalId(id);
    }
    public static List getClientes(){
        return ClienteDAO.getInstance().retrieveAll();
    }
    public static String getClienteNomeById(Integer id){
        return ClienteDAO.getInstance().retrieveNameById(id);
    }
    public static void createCliente(String nome,String end,String cep,String email,String tel){
        ClienteDAO.getInstance().create(nome, end, cep, email, tel);
    }
    public static void createAnimal(String nome, String especie, String raca, int idade, int dono_id){
        AnimalDAO.getInstance().create(nome, especie, raca, idade, dono_id);
    }
    public static void createRecepcionista(String nome, String email, String telefone, Double salario, String endereco){
        RecepcionistaDAO.getInstance().create(endereco, salario, nome, email, telefone);
    }
    public static void createVeterinario(String nome, String email, String telefone, Double salario, String especialidade){
        MedicoVeterinarioDAO.getInstance().create(salario, especialidade, nome, email, telefone);
    }
    public static void createUsuario(String tipo, String senha, Integer dn_id, Integer id_dono){
        UsuarioDAO.getInstance().create(tipo, senha, dn_id, id_dono);
    }
    public static Integer validatePasswordUser(String senha, Integer dn_id){
        Usuario user = UsuarioDAO.getInstance().validatePassword(dn_id, senha);
        if(user == null){
            return 0;
        }
        else if(user.getTipo().equals("rec")){
            return 1;
        }else if(user.getTipo().equals("vet")){
            return 2;
        }
        return 3;
        
    }
    public static List<String> getRecepcionistaDados(Integer dn_id){
        Recepcionista rec = RecepcionistaDAO.getInstance().retrieveById(dn_id);
        return List.of(rec.getNome(), rec.getEmail(), rec.getTelefone(),rec.getEndereco());
    }
    public static List getVeterinarios(){
        return MedicoVeterinarioDAO.getInstance().retrieveAll();
    }
    public static List getRecepcionista(){
        return RecepcionistaDAO.getInstance().retrieveAll();
    }
    public static List<String> getVeterinarioDados(Integer dn_id){
        MedicoVeterinario vet = MedicoVeterinarioDAO.getInstance().retrieveById(dn_id);
        return List.of(vet.getNome(), vet.getEspecialidade(), vet.getEmail(), vet.getTelefone());
    }
    public static Integer getVetIdByEmail(String email){
        return MedicoVeterinarioDAO.getInstance().retrieveVetIdByEmail(email);
    }
    public static String getVetNameById(Integer id){
        return MedicoVeterinarioDAO.getInstance().retrieveById(id).getNome();
    }
    public static Integer getDonoByAnimalId(Integer id){
        return AnimalDAO.getInstance().retrieveById(id).getDonoId();
    }
    public static String getAnimalNameById(Integer id){
        return AnimalDAO.getInstance().retrieveById(id).getNome();
    }
    public static String getEspecieNameById(Integer id){
        return AnimalDAO.getInstance().retrieveById(id).getEspecie();
    }
    public static String getRacaNameById(Integer id){
        return AnimalDAO.getInstance().retrieveById(id).getRaca();
    }
    public static Integer getRecIdByEmail(String email){
        return RecepcionistaDAO.getInstance().retrieveRecIdByEmail(email);
    }
    public static Integer getRecepcionistaIdByLogId(Integer dn_id){
        return RecepcionistaDAO.getInstance().retrieveById(UsuarioDAO.getInstance().retrieveByDnId(dn_id).getDonoID()).getId();
    }
    public static Integer getVeterinarioIdByLogId(Integer dn_id){
        return MedicoVeterinarioDAO.getInstance().retrieveById(UsuarioDAO.getInstance().retrieveByDnId(dn_id).getDonoID()).getId();
    }
    public static List getAnimals(){
        return AnimalDAO.getInstance().retrieveByOwnerId(clienteSelecionado.getId());
    }
    public static Cliente getClienteSelecionado(){
        return clienteSelecionado;
    }
    public static Animal getAnimalSelecionado(){
        return animalSelecionado;
    }
    public static Consulta getConsultaById(int consultaId) {
        return ConsultaDAO.getInstance().retrieveById(consultaId);
    }
    public static Integer getIdFromConsutaObj(Object c){
        return ((Consulta)c).getId();
    }
    public static void salvarDiagnostico(int consultaId, String diagnostico) {
        ConsultaDAO.getInstance().updateDiagnostico(consultaId, diagnostico);
    }
    public static String getDiagnostico(Integer consultaId){
        return ConsultaDAO.getInstance().retrieveDiagnostico(consultaId);
    }
    public static String getConsultaDate(Integer consultaId){
        return ConsultaDAO.getInstance().retrieveDate(consultaId);
    }

    public static Integer setMedicoId(Object mv){
        if(mv instanceof MedicoVeterinario){
            MedicoVeterinario mvi = (MedicoVeterinario) mv;
            return mvi.getId();
        }
        System.out.println(mv);
        return null;
    }
    public static void createConsulta(LocalDateTime dt, int donoId, int animalId, int vetId, Double preco){
        ConsultaDAO.getInstance().create(dt, "Consulta ainda nao realizada", animalId, vetId, preco);
    }
    public static Integer getConsultaIdSelecionada(){
        return consultaIdselecionada;
    }
    public static void excluirConsulta(Integer consultaId){
        ConsultaDAO.getInstance().delete(Controller.getConsultaById(consultaId));
    }
    public static List getClientesBySimilarName(String nome){
        return ClienteDAO.getInstance().retrieveBySimilarName(nome);
    }
    public static Usuario getUsuarioByVetId(Integer id){
        return UsuarioDAO.getInstance().retrieveUsuarioMVId(id);
    }
    public static Usuario getUsuarioByRecId(Integer id){
        return UsuarioDAO.getInstance().retrieveUsuarioRCId(id);
    }
    public static void setSelected(Object selected){
        if(selected instanceof Cliente){
            clienteSelecionado = (Cliente)selected;
            clienteSelecionadoTextField.setText(clienteSelecionado.getNome());
            animalSelecionadoTextField.setText("");
        }else if(selected instanceof Animal){
            animalSelecionado = (Animal) selected;
            animalSelecionadoTextField.setText(animalSelecionado.getNome());
        }else if(selected instanceof MedicoVeterinario){
            UsuarioDAO.getInstance().delete((UsuarioDAO.getInstance().retrieveUsuarioMVId(((MedicoVeterinario)selected).getId())));
        }else if(selected instanceof Recepcionista){
            UsuarioDAO.getInstance().delete((UsuarioDAO.getInstance().retrieveUsuarioRCId(((Recepcionista)selected).getId())));
        }else if(selected instanceof Consulta){
            consultaIdselecionada = ((Consulta) selected).getId();
        }
    }
    public static void setPermission(Integer level){
        Controller.permission_level = level;
    }
    public static Integer getPermission(){
        return Controller.permission_level;
    }
    public static Animal getAnimalById(Integer id){
        return AnimalDAO.getInstance().retrieveById(id);
    }
    public static Cliente getClienteById(Integer id){
        return ClienteDAO.getInstance().retrieveById(id);
    }
    public static boolean deleteAnimal(Animal animal){
        List<Consulta> c = Controller.getConsultasByAnimalId(animal.getId());
        if(c!=null){
        for(Consulta cc:c){
            Controller.excluirConsulta(cc.getId());
        }}
        Integer id = animal.getId();
        Controller.animalSelecionado = null;
        AnimalDAO.getInstance().delete(animal);
        if(Controller.getAnimalById(id) == null){
        return true;
        }else{
            Controller.animalSelecionado = Controller.getAnimalById(id);
            return false;
        }
    }
    public static boolean excluirCliente(Cliente cliente){
        List<Animal> a = Controller.getAnimals();
        if(a!=null){
            for(Animal aa: a){
                Controller.deleteAnimal(aa);
            }
        }
        Integer id = cliente.getId();
        Controller.clienteSelecionado = null;
        ClienteDAO.getInstance().delete(cliente);
        if(Controller.getClienteById(id)==null){
            return true;
        }else{
            Controller.clienteSelecionado = Controller.getClienteById(id);
            return false;
        }
    }
}
