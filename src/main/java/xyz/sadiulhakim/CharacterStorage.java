package xyz.sadiulhakim;

public class CharacterStorage {
    private static final CharacterNode characterNode;

    private CharacterStorage() {
    }

    public static CharacterStorage getInstance() {
        return new CharacterStorage();
    }

    static {
        characterNode = new CharacterNode('a');
        CharacterNode current = characterNode;

        for (char ch = 'b'; ch <= 'z'; ch++) {
            CharacterNode next = new CharacterNode(ch);
            current.setNext(next);
            next.setPrev(current);
            current = next;

            if (ch == 'z') {
                next.setNext(characterNode);
                characterNode.setPrev(next);
            }
        }


    }

    public CharacterNode get(char ch) {
        CharacterNode temp = characterNode;
        while (temp.getValue() != ch) {
            temp = temp.getNext();
        }

        return temp;
    }

    public CharacterNode getNext(CharacterNode node, int steps) {
        CharacterNode temp = node;
        for (int i = 1; i <= steps; i++) {
            temp = temp.getNext();
        }

        return temp;
    }

    public CharacterNode getPrev(CharacterNode node, int steps) {
        CharacterNode temp = node;
        for (int i = 1; i <= steps; i++) {
            temp = temp.getPrev();
        }

        return temp;
    }
}
