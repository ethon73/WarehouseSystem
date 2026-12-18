To use the placement system, just instantiate the placement system and call obj.PlaceBoxes(); IT HAS BEEN UPDATED AS OF the 18th MIDNIGHT IF THAT MATTERS TO YOUR GROUP

Generally, I think if there's any changes (i.e. if display gets User input to change box placement and stuff) placeBoxes should be called again automatically (?)
SO - as of now we set it up as it runs after receiving system has set up everything, and if there's ever a forceBox or unforceBox called, it automatically redoes the placement algorithm. IF THERES ANY OTHER CASES where the user effects placement, please call placeBoxes() again (and also lmk what these cases are and I can try make it easier)

Display- not sure where or how it will call force/unforce Box and when placement changes if a refresh is needed

worthy notes: the truck density method should never get an error from dividing by zero as the box itself has to fit space before the method is called; zero space left means the box cant fit so the truck density method is never called.


to do
addbox testing from displaySystem and its integration
javadoc documentation

toerhwise i believe everything else is in order
