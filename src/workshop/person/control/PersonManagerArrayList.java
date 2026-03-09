package workshop.person.control;

import java.util.ArrayList;
import java.util.List;
import workshop.person.entity.PersonEntity;

public class PersonManagerArrayList {
	public static void main(String[] args) {
		//arraylist 생성
		ArrayList<PersonEntity> personList = new ArrayList<>();
		List<PersonEntity> personList2 =new ArrayList<>();
		
		PersonManagerArrayList mgr = new PersonManagerArrayList();		
		mgr.fillPersons(personList2);
		
		mgr.showPersons(personList2);
		
		System.out.println(mgr.findByGender(personList2, '여'));
		
		mgr.showPerson(personList2, "김하늘");
		System.out.println(personList2.size());
	}

	public void showPersons(List<PersonEntity> persons) {
		//Enhanced for Loop
		for (PersonEntity person : persons) {
			System.out.println(person.getName() + "\t" + person.getGender() + "\t" + person.getPhone());
		}
	}

	//non-static method
	public void fillPersons(List<PersonEntity> persons) {
		//PersonEntity배열 초기화 
		persons.add( new PersonEntity("이성호","7212121028102", "인천 계양구", "032-392-2932"));
		persons.add( new PersonEntity("김하늘","7302132363217", "서울 강동구", "02-362-1932"));
		persons.add( new PersonEntity("박영수","7503111233201", "서울 성북구", "02-887-1542"));
		persons.add( new PersonEntity("나인수","7312041038988", "대전 유성구", "032-384-2223"));
		persons.add( new PersonEntity("홍정수","7606221021341", "서울 양천구", "02-158-7333"));
		persons.add( new PersonEntity("이미숙","7502142021321", "서울 강서구", "02-323-1934"));
	}
	
	
	public int findByGender(List<PersonEntity> persons, char gender) {
//		for (int i = 0; i < persons.length; i++) {
//			
//		}
		
		int genderCnt = 0;
		for (PersonEntity person : persons) {
			//char 타입은 primitive 타입으로 값을 비교할때 == 연산자를 사용해도 됨
			if(person.getGender() == gender) {
				genderCnt++;
			}
		}
		return genderCnt;
	}
	
	public void showPerson(List<PersonEntity> persons, String name) {
		for (PersonEntity person : persons) {
			//String은 reference 타입이므로 값을 비교할때 equals() 메서드를 사용해야 함
			if(person.getName().equals(name)) {
				System.out.println("[이름] " + person.getName());
				System.out.println("[성별] " + person.getGender());
				System.out.println("[전화번호] " + person.getPhone());
				System.out.println("[주소] " + person.getAddress());
				break;
			}
		}
	}
	
}
