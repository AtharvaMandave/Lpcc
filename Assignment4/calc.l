%{
#include "y.tab.h"
#include <math.h>
%}

%%

[0-9]+(\.[0-9]+)?    { yylval.dval = atof(yytext); return NUMBER; }

[a-z]                { yylval.dval = yytext[0] - 'a'; return VARIABLE; }

"sin"                { return SIN; }
"cos"                { return COS; }
"sqrt"               { return SQRT; }
"log"                { return LOG; }
"exp"                { return EXP; }

[ \t]                ;
\n                   return '\n';

.                    return yytext[0];

%%

int yywrap() {
    return 1;
}


yacc -d calc.y
lex calc.l
gcc y.tab.c lex.yy.c -lm -o calc
./calc