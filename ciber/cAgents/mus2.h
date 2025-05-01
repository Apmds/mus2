
/*
 * The simulator has a button that allows to stop the simulation,
 * in which case it not applies orders coming from the agent.
 */
void readSensors();

/*
 * This allows synchronize during n cycles,
 * keeping the motors orders sent before.
 */
void wait(unsigned int n);
