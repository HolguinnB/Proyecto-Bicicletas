package com.edu.uptc.handlingBikes.persistence;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

import com.edu.uptc.handlingBikes.enums.ETypeFile;
import com.edu.uptc.handlingBikes.interfaces.IActionsFile;
import com.edu.uptc.handlingBikes.model.User;

public class HandlingPersistenceUser extends FilePlain implements IActionsFile {

	private List<User> listUsers;
	public static String CODE_USER_SELECTED = "";
	
	public HandlingPersistenceUser() {
		this.listUsers = new ArrayList<>();
	}
	
	public Boolean addUser(String username, String password) {
		if(Boolean.FALSE.equals(this.findUserByUsernamePassword(username, password))) {
			this.listUsers.add(new User(username, password));
			return Boolean.TRUE;
		}
		return Boolean.FALSE;
	}
	
	public Boolean addUser(User user) {
		if (findUserByUsername(user.getUsername()) == null) {
			this.listUsers.add(user);
			return true;
		}
		return false;
	}
	
	public User findUserByUsername(String username) {
		for (User user : listUsers) {
			if (user.getUsername().equals(username)) {
				return user;
			}
		}
		return null;
	}
	
	public Boolean findUserByUsernamePassword(String nameUser, String password) {
		return listUsers.stream().anyMatch(u -> u.getUsername().equals(nameUser) 
	            		&& u.getPassword().equals(password));
	}
	
	public boolean deleteUser(String username) {
		User user = findUserByUsername(username);
		if (user != null) {
			listUsers.remove(user);
			return true;
		}
		return false;
	}

	public void sortUsersByUsername() {
		listUsers.sort((u1, u2) -> u1.getUsername().compareToIgnoreCase(u2.getUsername()));
	}
	
	public int removeDuplicateUsers() {
		List<User> uniqueUsers = new ArrayList<>();
		int initialSize = listUsers.size();
		
		for (User user : listUsers) {
			if (uniqueUsers.stream().noneMatch(u -> u.getUsername().equals(user.getUsername()))) {
				uniqueUsers.add(user);
			}
		}
		
		listUsers = uniqueUsers;
		return initialSize - listUsers.size();
	}
	
	@Override
	public void loadFile(ETypeFile eTypeFile) {
		if(ETypeFile.SER.equals(eTypeFile)) {
			this.loadFileSerializate();
		}
	}

	@Override
	public void dumpFile(ETypeFile eTypeFile) {
		if(ETypeFile.SER.equals(eTypeFile)) {
			this.dumpFileSerializate();
		}
	}
	
	public void exportFile(ETypeFile fileType, String filePath) {
		if (ETypeFile.SER.equals(fileType)) {
			exportFileSerializate(filePath);
		}
	}
	
	private void dumpFileSerializate() {
		try (FileOutputStream fileOut = new FileOutputStream(
				this.config.getPathFiles()
				.concat(this.config.getNameFileUserSer()));
	             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
	            out.writeObject(this.listUsers);
	    } catch (IOException i) {
	    	i.printStackTrace();
	    }
	}
	
	private void exportFileSerializate(String filePath) {
		try (FileOutputStream fileOut = new FileOutputStream(filePath);
	             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
	            out.writeObject(this.listUsers);
	    } catch (IOException i) {
	    	i.printStackTrace();
	    }
	}
	
	@SuppressWarnings("unchecked")
	private void loadFileSerializate() {
		try (FileInputStream fileIn = new FileInputStream(
				this.config.getPathFiles()
				.concat(this.config.getNameFileUserSer()));
	             ObjectInputStream in = new ObjectInputStream(fileIn)) {
			this.listUsers = (List<User>) in.readObject();
		} catch (IOException i) {
			i.printStackTrace();
		} catch (ClassNotFoundException c) {
			c.printStackTrace();
	    }
	}
	
	@SuppressWarnings("unchecked")
	public void importFileSerializate(String filePath) {
		try (FileInputStream fileIn = new FileInputStream(filePath);
	             ObjectInputStream in = new ObjectInputStream(fileIn)) {
			List<User> importedUsers = (List<User>) in.readObject();
			this.listUsers.addAll(importedUsers);
		} catch (IOException i) {
			i.printStackTrace();
		} catch (ClassNotFoundException c) {
			c.printStackTrace();
	    }
	}

	public List<User> getListUsers() {
		return listUsers;
	}

	public void setListUsers(List<User> listUsers) {
		this.listUsers = listUsers;
	}
}