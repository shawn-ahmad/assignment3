package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import sait.sll.utility.*;

class LinkedListTest {
	/**
	 * Contains the linked list that is manipulated in each test.
	 */
	private LinkedListADT linkedList;
	
	/**
	 * @throws java.lang.Exception
	 */
	@BeforeEach
	void setUp() throws Exception {

		// Create your concrete linked list class and assign to linkedList.
//		this.linkedList = new SLL<>();
		linkedList = new SLL<>();

	}

	/**
	 * @throws java.lang.Exception
	 */
	@AfterEach
	void tearDown() throws Exception {
		this.linkedList.clear();
	}

	/**
	 * Test the linked list is empty.
	 */
	@Test
	void testIsEmpty() {
		assertTrue(this.linkedList.isEmpty());
		assertEquals(0, this.linkedList.size());
	}
	
	/**
	 * Tests appending elements to the linked list.
	 */
	@Test
	void testAppendNode() {
		this.linkedList.append("a");
		this.linkedList.append("b");
		this.linkedList.append("c");
		this.linkedList.append("d");
		
		/**
		 * Linked list should now be:
		 * 
		 * a -> b -> c -> d
		 */
		
		// Test the linked list is not empty.
		assertFalse(this.linkedList.isEmpty());
		
		// Test the size is 4
		assertEquals(4, this.linkedList.size());

		// Test the first node value is a
		assertEquals("a", this.linkedList.retrieve(0));

		// Test the second node value is b
		assertEquals("b", this.linkedList.retrieve(1));
		
		// Test the third node value is c
		assertEquals("c", this.linkedList.retrieve(2));
		
		// Test the fourth node value is d
		assertEquals("d", this.linkedList.retrieve(3));
	}

	/**
	 * Tests prepending nodes to linked list.
	 */
	@Test
	void testPrependNodes() {
		this.linkedList.prepend("a");
		this.linkedList.prepend("b");
		this.linkedList.prepend("c");
		this.linkedList.prepend("d");
		
		/**
		 * Linked list should now be:
		 * 
		 * d -> c -> b -> a
		 */
		
		// Test the linked list is not empty.
		assertFalse(this.linkedList.isEmpty());
		
		// Test the size is 4
		assertEquals(4, this.linkedList.size());

		// Test the first node value is a
		assertEquals("d", this.linkedList.retrieve(0));

		// Test the second node value is b
		assertEquals("c", this.linkedList.retrieve(1));
		
		// Test the third node value is c
		assertEquals("b", this.linkedList.retrieve(2));
		
		// Test the fourth node value is d
		assertEquals("a", this.linkedList.retrieve(3));
	}
	
	/**
	 * Tests inserting node at valid index.
	 */
	@Test
	void testInsertNode() {
		this.linkedList.append("a");
		this.linkedList.append("b");
		this.linkedList.append("c");
		this.linkedList.append("d");
		
		this.linkedList.insert("e", 2);
		
		/**
		 * Linked list should now be:
		 * 
		 * a -> b -> e -> c -> d
		 */
		
		// Test the linked list is not empty.
		assertFalse(this.linkedList.isEmpty());
		
		// Test the size is 4
		assertEquals(5, this.linkedList.size());

		// Test the first node value is a
		assertEquals("a", this.linkedList.retrieve(0));

		// Test the second node value is b
		assertEquals("b", this.linkedList.retrieve(1));
		
		// Test the third node value is e
		assertEquals("e", this.linkedList.retrieve(2));
		
		// Test the third node value is c
		assertEquals("c", this.linkedList.retrieve(3));
		
		// Test the fourth node value is d
		assertEquals("d", this.linkedList.retrieve(4));
	}
	
	/**
	 * Tests replacing existing nodes data.
	 */
	@Test
	void testReplaceNode() {
		this.linkedList.append("a");
		this.linkedList.append("b");
		this.linkedList.append("c");
		this.linkedList.append("d");
		
		this.linkedList.replace("e", 2);
		
		/**
		 * Linked list should now be:
		 * 
		 * a -> b -> e -> d
		 */
		
		// Test the linked list is not empty.
		assertFalse(this.linkedList.isEmpty());
		
		// Test the size is 4
		assertEquals(4, this.linkedList.size());

		// Test the first node value is a
		assertEquals("a", this.linkedList.retrieve(0));

		// Test the second node value is b
		assertEquals("b", this.linkedList.retrieve(1));
		
		// Test the third node value is e
		assertEquals("e", this.linkedList.retrieve(2));
		
		// Test the fourth node value is d
		assertEquals("d", this.linkedList.retrieve(3));
	}
	
	/**
	 * Tests deleting node from linked list.
	 */
	@Test
	void testDeleteNode() {
		this.linkedList.append("a");
		this.linkedList.append("b");
		this.linkedList.append("c");
		this.linkedList.append("d");
		
		this.linkedList.delete(2);
		
		/**
		 * Linked list should now be:
		 * 
		 * a -> b -> d
		 */
		
		// Test the linked list is not empty.
		assertFalse(this.linkedList.isEmpty());
		
		// Test the size is 4
		assertEquals(3, this.linkedList.size());

		// Test the first node value is a
		assertEquals("a", this.linkedList.retrieve(0));

		// Test the second node value is b
		assertEquals("b", this.linkedList.retrieve(1));
		
		// Test the fourth node value is d
		assertEquals("d", this.linkedList.retrieve(2));
	}
	
	/**
	 * Tests finding and retrieving node in linked list.
	 */
	@Test
	void testFindNode() {
		this.linkedList.append("a");
		this.linkedList.append("b");
		this.linkedList.append("c");
		this.linkedList.append("d");
		
		/**
		 * Linked list should now be:
		 * 
		 * a -> b -> c -> d
		 */
		
		boolean contains = this.linkedList.contains("b");
		assertTrue(contains);
		
		int index = this.linkedList.indexOf("b");
		assertEquals(1, index);
		
		String value = (String) this.linkedList.retrieve(1);
		assertEquals("b", value);
	}

	// Added tests

	/** Tests clearing all elements from the list. */
	@Test
	void testClearList() {
		this.linkedList.append("a");
		this.linkedList.append("b");
		this.linkedList.append("c");
		this.linkedList.append("d");

		this.linkedList.clear();

		assertTrue(this.linkedList.isEmpty());
		assertEquals(0, this.linkedList.size());
	}

	/** Tests contains() for both present and missing elements. */
	@Test
	void testsContainsInList() {
		this.linkedList.append("a");
		this.linkedList.append("b");
		this.linkedList.append("c");
		this.linkedList.append("d");

		assertTrue(this.linkedList.contains("a"));
		assertTrue(this.linkedList.contains("b"));
		assertTrue(this.linkedList.contains("c"));
		assertTrue(this.linkedList.contains("d"));
		assertFalse(this.linkedList.contains("z"));
	}

	/** Tests size() after mixed list modifications. */
	@Test
	void testListSize() {
		this.linkedList.append("a");
		this.linkedList.prepend("b");
		this.linkedList.insert("c", 1);
		this.linkedList.replace("d", 0);
		this.linkedList.delete(1);

		assertEquals(2, this.linkedList.size());
	}

	/** Tests deleting from the beginning of the list. */
	@Test
	void testDeleteFirstNode() {
		this.linkedList.append("a");
		this.linkedList.append("b");
		this.linkedList.append("c");

		this.linkedList.delete(0);

		assertEquals(2, this.linkedList.size());
		assertEquals("b", this.linkedList.retrieve(0));
		assertEquals("c", this.linkedList.retrieve(1));
	}

	/** Tests deleting from the end of the list. */
	@Test
	void testDeleteLastNode() {
		this.linkedList.append("a");
		this.linkedList.append("b");
		this.linkedList.append("c");

		this.linkedList.delete(2);

		assertEquals(2, this.linkedList.size());
		assertEquals("a", this.linkedList.retrieve(0));
		assertEquals("b", this.linkedList.retrieve(1));
	}

	/** Tests indexOf() with value equality and a missing element. */
	@Test
	void testIndexOfNotFoundAndEquals() {
		this.linkedList.append("a");
		this.linkedList.append("b");

		// Verify equals() matching with a distinct String instance
		assertEquals(1, this.linkedList.indexOf(new String("b")));
		assertEquals(-1, this.linkedList.indexOf("z"));
	}

	/** Tests that invalid indices throw IndexOutOfBoundsException. */
	@Test
	void testIndexOutOfBounds() {
		this.linkedList.append("a");

		assertThrows(IndexOutOfBoundsException.class, () -> this.linkedList.insert("x", -1));
		assertThrows(IndexOutOfBoundsException.class, () -> this.linkedList.insert("x", 2));
		assertThrows(IndexOutOfBoundsException.class, () -> this.linkedList.replace("x", 1));
		assertThrows(IndexOutOfBoundsException.class, () -> this.linkedList.delete(1));
		assertThrows(IndexOutOfBoundsException.class, () -> this.linkedList.retrieve(1));
	}

}
