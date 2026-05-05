%{
#include <stdio.h>
#include <stdlib.h>
#include <math.h>

int yylex();
void yyerror(const char *s);

double vars[26]; // variables a-z
%}

%union {
    double dval;
}

%token <dval> NUMBER
%token <dval> VARIABLE
%token SIN COS SQRT LOG EXP

%type <dval> expr

%left '+' '-'
%left '*' '/'
%right '^'
%right UMINUS

%%

input:
    | input line
    ;

line:
      '\n'
    | expr '\n'   { printf("Result = %lf\n", $1); }
    | VARIABLE '=' expr '\n' {
            vars[(int)$1] = $3;
            printf("Assigned\n");
      }
    ;

expr:
      NUMBER              { $$ = $1; }
    | VARIABLE            { $$ = vars[(int)$1]; }
    | expr '+' expr       { $$ = $1 + $3; }
    | expr '-' expr       { $$ = $1 - $3; }
    | expr '*' expr       { $$ = $1 * $3; }
    | expr '/' expr       { $$ = $1 / $3; }
    | expr '^' expr       { $$ = pow($1, $3); }
    | '(' expr ')'        { $$ = $2; }
    | '-' expr %prec UMINUS { $$ = -$2; }

    | SIN '(' expr ')'    { $$ = sin($3); }
    | COS '(' expr ')'    { $$ = cos($3); }
    | SQRT '(' expr ')'   { $$ = sqrt($3); }
    | LOG '(' expr ')'    { $$ = log($3); }
    | EXP '(' expr ')'    { $$ = exp($3); }
    ;

%%

void yyerror(const char *s) {
    printf("Error: %s\n", s);
}

int main() {
    printf("Enter expressions:\n");
    yyparse();
    return 0;
}