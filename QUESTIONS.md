# Questions I had during development

1. How soon should I report to the user their tax?
    - I decided to report it at end of day.

2. Edge case: If the vehicle passes through 10 tolls, 10 minutes apart, I know highest amount in 60 min period is taken into account. But since I am calculating tax at end of day, what happens at midnight?
3. Edge case: What if I need to report to user their tax by SMS after every elapsed hour? (Ok answered it)
4. 