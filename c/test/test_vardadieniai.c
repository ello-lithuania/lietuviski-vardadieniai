#include <stdio.h>
#include "vardadieniai.h"

int main(void) {
    const char *names[32];
    int days[8];
    size_t n = vardadieniai_names_on(1, 1, names, 32);
    size_t k = vardadieniai_days_for("Kazimieras", days, 8);
    if (n == 0 || k == 0) { printf("FAIL\n"); return 1; }
    printf("ok %zu %s\n", n, names[0]);
    return 0;
}
