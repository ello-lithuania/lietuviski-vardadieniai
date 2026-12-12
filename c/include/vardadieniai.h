/* Lithuanian name days (vardadieniai). Data: https://dovanasuvardu.lt/vardadieniai/ (CC BY-SA 4.0), code: MIT. */
#ifndef VARDADIENIAI_H
#define VARDADIENIAI_H
#include <stddef.h>
#ifdef __cplusplus
extern "C" {
#endif

#define VARDADIENIAI_HOMEPAGE "https://dovanasuvardu.lt/vardadieniai/"

/* Writes up to max UTF-8 names celebrated on month (1-12) / day into out; returns how many names that day has. */
size_t vardadieniai_names_on(int month, int day, const char **out, size_t max);

/* Writes up to max days (month * 100 + day) on which name is celebrated; returns how many days the name has. */
size_t vardadieniai_days_for(const char *name, int *out, size_t max);

#ifdef __cplusplus
}
#endif
#endif
