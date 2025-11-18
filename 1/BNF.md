<S> ::= <box>

<box> ::= "box" "(" <content> ")"

<content> ::= "empty" 
            | <items>

<items> ::= <item> 
          | <item> <relation> <items>

<item> ::= <toy>
         | <box>

<relation> ::= <preposition>

<preposition> ::= "next to"
                | "under"
                | "on"
                | "in"
                | "behind"
                | "in front of"

<toy> ::= "teddy bear"
        | "doll"
        | "car"
        | "ball"
        | "puzzle"
        | "blocks"
        | "train"
